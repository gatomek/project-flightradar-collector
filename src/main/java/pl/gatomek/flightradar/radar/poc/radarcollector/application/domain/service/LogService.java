package pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftNotification;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.Category;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.port.in.LogPort;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.port.out.LogQueryPort;

@RequiredArgsConstructor
@Service
public class LogService implements LogPort {

    private final LogQueryPort logQueryPort;

    @Override
    public AircraftNotification getLogs(Category category) {
        return logQueryPort.getLogs(category);
    }
}
