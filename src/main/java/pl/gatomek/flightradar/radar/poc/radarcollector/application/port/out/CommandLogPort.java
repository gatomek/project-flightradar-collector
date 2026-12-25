package pl.gatomek.flightradar.radar.poc.radarcollector.application.port.out;

import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftExtendedLog;

import java.time.Instant;
import java.util.List;

public interface CommandLogPort {
    void notify(Instant timestamp, List<AircraftExtendedLog> aircraftLogs);

    void cleanUp();
}
