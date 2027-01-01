package pl.gatomek.flightradar.radar.poc.radarcollector.adapter.in.rabbit.mapper;

import org.mapstruct.Mapper;
import pl.gatomek.flightradar.radar.poc.radarcollector.adapter.in.rabbit.model.AircraftNotificationDto;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.domain.model.AircraftNotification;

@Mapper(componentModel = "spring")
public interface RabbitAircraftNotificationMapper {
    AircraftNotification toDomain(AircraftNotificationDto dto);
}
