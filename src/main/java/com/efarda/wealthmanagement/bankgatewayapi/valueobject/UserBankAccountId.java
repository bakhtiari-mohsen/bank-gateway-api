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
public class UserBankAccountId implements Serializable {
    @Convert(converter = UUIDAttributeConverter.class)
    private UUID userBankAccountId;

    @JsonCreator
    public static UserBankAccountId ofUUID(UUID string) {
        requireNonNull(string);

        return new UserBankAccountId(string);
    }

    public static UserBankAccountId random() {
        return ofUUID(UUID.randomUUID());
    }

    @JsonValue
    public UUID toUUID() {
        return userBankAccountId;
    }

    @Override
    public String toString() {
        return userBankAccountId.toString();
    }

    @Component
    private static final class UserBankAccountIdConverter implements Converter<String, UserBankAccountId> {

        @Override
        public @Nullable UserBankAccountId convert(String source) {
            if (!StringUtils.hasText(source)) return null;

            return UserBankAccountId.ofUUID(UUID.fromString(source));
        }
    }
}
