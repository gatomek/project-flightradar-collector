package pl.gatomek.flightradar.radar.poc.radarcollector.adapter.in.rabbit.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.List;

@Data
public class AircraftNotificationDto {

    @JsonProperty("ac")
    private List<AircraftLogDto> aircraftLogs;

    @JsonProperty("msg")
    private String status;

    @JsonProperty("now")
    private long timestamp;

    private int total;

    private long ctime;

    private long ptime;
}
