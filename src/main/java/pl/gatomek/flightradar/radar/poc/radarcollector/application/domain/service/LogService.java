package pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftNotification;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.Category;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.port.in.LogUseCase;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.port.out.QueryLogPort;

@RequiredArgsConstructor
@Service
public class LogService implements LogUseCase {

    private final QueryLogPort queryLogPort;

    @Override
    public AircraftNotification getLogs(Category category) {
        return queryLogPort.getLogs(category);
    }
}
