package com.efarda.wealthmanagement.bankgatewayapi.valueobject;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.persistence.Convert;
import jakarta.persistence.Embeddable;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldNameConstants;
import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.io.Serializable;
import java.util.UUID;

import static java.util.Objects.requireNonNull;

@Embeddable
@EqualsAndHashCode
@FieldNameConstants
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class ConsentId implements Serializable {
    @Convert(converter = UUIDAttributeConverter.class)
    private UUID consentId;

    @JsonCreator
    public static ConsentId ofUUID(UUID string) {
        requireNonNull(string);

        return new ConsentId(string);
    }

    public static ConsentId random() {
        return ofUUID(UUID.randomUUID());
    }

    @JsonValue
    public UUID toUUID() {
        return consentId;
    }

    @Override
    public String toString() {
        return consentId.toString();
    }

    @Component
    private static final class ConsentIdConverter implements Converter<String, ConsentId> {

        @Override
        public @Nullable ConsentId convert(String source) {
            if (!StringUtils.hasText(source)) return null;

            return ConsentId.ofUUID(UUID.fromString(source));
        }
    }
}
