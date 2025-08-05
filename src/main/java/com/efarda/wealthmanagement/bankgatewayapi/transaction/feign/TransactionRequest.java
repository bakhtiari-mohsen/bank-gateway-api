package com.efarda.wealthmanagement.bankgatewayapi.transaction.feign;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.ZonedDateTime;

@Data
public class TransactionRequest {
    @Size(max = 100)
    private String consentId;

    @Size(max = 100)
    private String userId;

    @Size(min = 1, max = 100)
    @NotNull
    private String bankAccountId;

    private String bankAccountNo;

    private String bankId;

    @NotNull
    private ZonedDateTime fromDateTime;

    private ZonedDateTime toDateTime;
}
