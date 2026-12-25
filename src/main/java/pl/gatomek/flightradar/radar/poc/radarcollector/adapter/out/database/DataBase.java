package pl.gatomek.flightradar.radar.poc.radarcollector.adapter.out.database;

import org.springframework.stereotype.Component;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftExtendedLog;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftLog;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftNotification;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.Category;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.port.out.CleanUpDataPort;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.port.out.LogQueryPort;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.port.out.NotificationCommandPort;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.stream.Stream;

@Component
class DataBase implements NotificationCommandPort, LogQueryPort, CleanUpDataPort {

    private final Map<String, AircraftExtendedLog> cache = HashMap.newHashMap(2500);
    private final ReentrantReadWriteLock readWriteLock = new ReentrantReadWriteLock();
    private final Lock readLock = readWriteLock.readLock();
    private final Lock writeLock = readWriteLock.writeLock();

    @Override
    public AircraftNotification getLogs(Category category) {
        List<AircraftLog> logs;

        readLock.lock();
        try {
            Stream<AircraftExtendedLog> stream = cache.values().stream();
            if (Category.MILITARY == category) {
                stream = stream.filter(AircraftExtendedLog::isMilitary);
            } else if (Category.INTERESTING == category) {
                stream = stream.filter(AircraftExtendedLog::isInteresting);
            }
            logs = stream.map(AircraftExtendedLog::log).toList();
        } finally {
            readLock.unlock();
        }

        AircraftNotification an = new AircraftNotification();
        an.setAircraftLogs(logs);
        an.setTimestamp(Instant.now().toEpochMilli());
        an.setTotal(logs.size());

        return an;
    }

    @Override
    public void cleanUp() {
        Instant filterTimestamp = Instant.now().minus(2, ChronoUnit.MINUTES);
        writeLock.lock();
        try {
            cache.entrySet().removeIf(p -> p.getValue().log().getTimestamp().isBefore(filterTimestamp));
        } finally {
            writeLock.unlock();
        }
    }

    @Override
    public void notify(Instant timestamp, List<AircraftExtendedLog> aircraftLogs) {
        writeLock.lock();
        try {
            for (AircraftExtendedLog newAircraftLog : aircraftLogs) {
                String icao = newAircraftLog.log().getIcao();
                newAircraftLog.log().setTimestamp(timestamp);

                AircraftExtendedLog oldAircraftLog = cache.get(icao);
                if (oldAircraftLog == null) {
                    cache.put(icao, newAircraftLog);
                    continue;
                }

                Instant oldTimestamp = oldAircraftLog.log().getTimestamp();
                Instant newTimestamp = newAircraftLog.log().getTimestamp();

                if (newTimestamp.isAfter(oldTimestamp)) {
                    cache.put(icao, newAircraftLog);
                }
            }
        } finally {
            writeLock.unlock();
        }
    }
}
