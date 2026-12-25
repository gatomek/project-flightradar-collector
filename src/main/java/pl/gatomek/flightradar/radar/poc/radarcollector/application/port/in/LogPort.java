package pl.gatomek.flightradar.radar.poc.radarcollector.application.port.in;

import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftNotification;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.Category;

public interface LogPort {
    AircraftNotification getLogs(Category category);
}
