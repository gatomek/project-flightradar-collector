package pl.gatomek.flightradar.radar.poc.radarcollector.application.port.out;

import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftNotification;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.Category;

public interface LogQueryPort {
    AircraftNotification getLogs(Category category);
}
