package pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model;

import lombok.Data;

import java.util.List;

@Data
public class AircraftNotification {
    private List<AircraftLog> aircraftLogs;
    private String status;
    private long timestamp;
    private int total;
    private long ctime;
    private long ptime;
}
