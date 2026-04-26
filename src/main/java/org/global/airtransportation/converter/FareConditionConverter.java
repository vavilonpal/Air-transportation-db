package org.global.airtransportation.converter;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.global.airtransportation.enums.FareCondition;

import static org.global.airtransportation.enums.FareCondition.ECONOMY;

@Converter(autoApply = false)
public class FareConditionConverter implements AttributeConverter<FareCondition, String> {

    @Override
    public String convertToDatabaseColumn(FareCondition attribute) {
        if (attribute == null) return null;
        return switch (attribute) {
            case ECONOMY -> "Economy";
            case COMFORT -> "Comfort";
            case BUSINESS -> "Business";
        };
    }

    @Override
    public FareCondition convertToEntityAttribute(String dbData) {
        if (dbData == null) return null;
        return switch (dbData) {
            case "Economy" -> FareCondition.ECONOMY;
            case "Comfort" -> FareCondition.COMFORT;
            case "Business" -> FareCondition.BUSINESS;
            default -> throw new IllegalArgumentException("Unknown value: " + dbData);
        };
    }
}
