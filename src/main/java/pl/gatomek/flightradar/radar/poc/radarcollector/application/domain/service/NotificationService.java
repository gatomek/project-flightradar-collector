package pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftExtendedLog;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftNotification;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.tools.LogExtender;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.port.in.NotificationPort;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.port.out.NotificationCommandPort;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService implements NotificationPort {
    private final NotificationCommandPort notificationCommandPort;

    @Override
    public void notify(AircraftNotification an) {
        Instant notificationTimestamp = Instant.ofEpochMilli(an.getTimestamp());
        List<AircraftExtendedLog> logs = an.getAircraftLogs().stream()
                .map(LogExtender::toExtended)
                .toList();

        notificationCommandPort.notify(notificationTimestamp, logs);
    }
}
