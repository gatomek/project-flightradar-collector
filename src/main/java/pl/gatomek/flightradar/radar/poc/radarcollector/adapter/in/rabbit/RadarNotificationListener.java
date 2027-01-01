package pl.gatomek.flightradar.radar.poc.radarcollector.adapter.in.rabbit;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.core.MessageProperties;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import pl.gatomek.flightradar.radar.poc.radarcollector.adapter.in.rabbit.mapper.RabbitAircraftNotificationMapper;
import pl.gatomek.flightradar.radar.poc.radarcollector.adapter.in.rabbit.model.AircraftNotificationDto;
import pl.gatomek.flightradar.radar.poc.radarcollector.application.port.in.NotificationUseCase;
import tools.jackson.databind.ObjectMapper;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPInputStream;

@RequiredArgsConstructor
@Slf4j
@Component
public class RadarNotificationListener {
    private static final String GZIP = "gzip";
    private static final String NOTIFICATION_QUEUE_NAME = "RADAR_DATA";
    private final ObjectMapper objectMapper;
    private final NotificationUseCase notificationUseCase;
    private final RabbitAircraftNotificationMapper mapper;

    @RabbitListener(queues = NOTIFICATION_QUEUE_NAME)
    public void receiveMessage(Message message) {
        MessageProperties messageProperties = message.getMessageProperties();

        try {
            String contentEncoding = messageProperties.getContentEncoding();
            if (GZIP.equals(contentEncoding)) {
                notificationUseCase.notify(mapper.toDomain(fromGZip(message.getBody())));
                return;
            }

            throw new UnsupportedOperationException("Content encoding not supported: "
                    + (contentEncoding != null ? contentEncoding : "none"));
        } catch (Exception e) {
            log.error("Receive message error", e);
        }
    }

    private AircraftNotificationDto fromGZip(byte[] bytes) throws IOException {
        try (ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bytes);
             GZIPInputStream gzipInputStream = new GZIPInputStream(byteArrayInputStream);
             InputStreamReader inputStreamReader = new InputStreamReader(gzipInputStream, StandardCharsets.UTF_8)) {
            return objectMapper.readValue(inputStreamReader, AircraftNotificationDto.class);
        }
    }
}
