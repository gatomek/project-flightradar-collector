package pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.tools;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftExtendedLog;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftLog;

import java.util.Optional;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class LogExtender {
    public static AircraftExtendedLog toExtended(AircraftLog log) {
        return new AircraftExtendedLog(log, isMilitary(log), isInteresting(log));
    }

    private static boolean isMilitary(AircraftLog log) {
        return Optional.ofNullable(log.getDbFlags()).map(flags -> (flags & 1) == 1).orElse(false);
    }

    private static boolean isInteresting(AircraftLog log) {
        return Optional.ofNullable(log.getDbFlags()).map(flags -> (flags & 2) == 2).orElse(false);
    }
}
