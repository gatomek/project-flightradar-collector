package pl.gatomek.flightradar.radar.poc.radarcollector.adapter.in.rabbit.converter;

import tools.jackson.databind.util.StdConverter;

public class UpperCaseConverter extends StdConverter<String, String> {
    @Override
    public String convert(String value) {
        if (value == null) {
            return null;
        }

        return value.toUpperCase();
    }
}
