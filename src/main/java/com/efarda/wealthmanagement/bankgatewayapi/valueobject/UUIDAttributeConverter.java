package com.efarda.wealthmanagement.bankgatewayapi.valueobject;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.util.UUID;

import static java.util.Objects.isNull;

@Converter(autoApply = true)
public class UUIDAttributeConverter implements AttributeConverter<UUID, String> {

    @SuppressWarnings("ConstantValue")
    @Override
    public String convertToDatabaseColumn(UUID attribute) {
        return (isNull(attribute)) ? null : attribute.toString();
    }

    @SuppressWarnings("ConstantValue")
    @Override
    public UUID convertToEntityAttribute(String dbData) {
        return (isNull(dbData)) ? null : UUID.fromString(dbData);
    }
}
