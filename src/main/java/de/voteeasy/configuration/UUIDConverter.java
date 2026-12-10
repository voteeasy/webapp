package de.voteeasy.configuration;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.util.UUID;

@Converter(autoApply = true)
public class UUIDConverter implements AttributeConverter<UUID, UUID> {
    @Override
    public UUID convertToDatabaseColumn(final UUID attribute) {
        return attribute;
    }

    @Override
    public UUID convertToEntityAttribute(final UUID dbData) {
        return dbData;
    }
}
