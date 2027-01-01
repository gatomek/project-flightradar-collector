package pl.gatomek.flightradar.radar.poc.radarcollector.adapter.in.rabbit.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import pl.gatomek.flightradar.radar.poc.radarcollector.adapter.in.rabbit.converter.TrimConverter;
import pl.gatomek.flightradar.radar.poc.radarcollector.adapter.in.rabbit.converter.UpperCaseConverter;
import tools.jackson.databind.annotation.JsonDeserialize;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AircraftLogDto {
    @JsonIgnore
    private Instant timestamp;

    @JsonProperty("hex")
    @JsonDeserialize(converter = UpperCaseConverter.class)
    private String icao;

    @JsonProperty("flight")
    @JsonDeserialize(converter = TrimConverter.class)
    private String flight;

    @JsonProperty("r")
    private String registerNumber;

    @JsonProperty("t")
    private String type;

    @JsonProperty("desc")
    private String desc;

    @JsonProperty("lat")
    private BigDecimal latitude;

    @JsonProperty("lon")
    private BigDecimal longitude;

    @JsonProperty("alt_baro")
    private String barometricAltitude;

    @JsonProperty("alt_geom")
    private String geometricAltitude;

    @JsonProperty("mach")
    private BigDecimal mach;

    @JsonProperty("category")
    private String emitterCategory;

    @JsonProperty("emergency")
    private String emergency;

    @JsonProperty("dbFlags")
    private Integer dbFlags;

    @JsonProperty("messages")
    private Integer messages;

    @JsonProperty("mag_heading")
    private BigDecimal magneticHeading;

    @JsonProperty("true_heading")
    private BigDecimal trueHeading;

    @JsonProperty("nav_modes")
    private List<String> navModes;

    @JsonProperty("squawk")
    private String squawk;

    @JsonProperty("gs")
    private String groundSpeed;
}
