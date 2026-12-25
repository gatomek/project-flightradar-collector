package pl.gatomek.flightradar.radar.poc.radarcollector.adapter.in.rest;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftNotification;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.Category;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.port.in.LogUseCase;

@Slf4j
@RequiredArgsConstructor
@RestController
public class AircraftLogRestController {
    private final LogUseCase logUseCase;

    @GetMapping(value = "/logs")
    public AircraftNotification getAircraftNotification(@RequestParam(required = false) Category category) {
        AircraftNotification aircraftNotification = logUseCase.getLogs(category);
        log.info("Request for {} logs: {}", category, aircraftNotification.getTotal());
        return aircraftNotification;
    }
}
