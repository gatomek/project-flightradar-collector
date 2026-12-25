package pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model;

public record AircraftExtendedLog(
        AircraftLog log,
        boolean isMilitary,
        boolean isInteresting) {
}
