package org.global.airtransportation.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.global.airtransportation.enums.FlightStatus;

@Converter
public class FlightStatusConverter implements AttributeConverter<FlightStatus, String> {

    @Override
    public String convertToDatabaseColumn(FlightStatus attribute) {
        if (attribute == null) return null;
        return switch (attribute) {
            case SCHEDULED -> "Scheduled";
            case ON_TIME -> "On Time";
            case DELAYED -> "Delayed";
            case DEPARTED -> "Departed";
            case ARRIVED -> "Arrived";
            case CANCELLED -> "Cancelled";
        };
    }

    @Override
    public FlightStatus convertToEntityAttribute(String dbData) {
        if (dbData == null) return null;
        return switch (dbData) {
            case "Scheduled" -> FlightStatus.SCHEDULED;
            case "On Time" -> FlightStatus.ON_TIME;
            case "Delayed" -> FlightStatus.DELAYED;
            case "Departed" -> FlightStatus.DEPARTED;
            case "Arrived" -> FlightStatus.ARRIVED;
            case "Cancelled" -> FlightStatus.CANCELLED;
            default -> throw new IllegalArgumentException("Unknown status: " + dbData);
        };
    }
}