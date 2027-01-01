package pl.gatomek.flightradar.radar.poc.radarcollector.adapter.in.rest.mapper;

import org.mapstruct.Mapper;
import pl.gatomek.flightradar.radar.poc.radarcollector.adapter.in.rest.model.AircraftLogDto;
import pl.gatomek.flightradar.radar.poc.radarcollector.adapter.in.rest.model.AircraftNotificationDto;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftLog;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftNotification;

@Mapper(componentModel = "spring")
public interface RestAircraftNotificationMapper {
    AircraftNotificationDto toDto(AircraftNotification aircraftNotification);
    AircraftLogDto toDto(AircraftLog aircraftLog);
}
