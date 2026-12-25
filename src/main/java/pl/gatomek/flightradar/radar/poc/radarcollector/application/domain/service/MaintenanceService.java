package pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.port.in.MaintenancePort;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.port.out.CommandLogPort;

@RequiredArgsConstructor
@Service
class MaintenanceService implements MaintenancePort {

    private final CommandLogPort commandLogPort;

    @Override
    public void maintain() {
        commandLogPort.cleanUp();
    }
}
