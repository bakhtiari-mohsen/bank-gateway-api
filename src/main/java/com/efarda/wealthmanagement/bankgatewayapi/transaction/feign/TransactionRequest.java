package com.efarda.wealthmanagement.bankgatewayapi.transaction.feign;

import com.efarda.wealthmanagement.bankgatewayapi.valueobject.ConsentId;
import com.efarda.wealthmanagement.bankgatewayapi.valueobject.UserBankAccountId;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.ZonedDateTime;

@Data
public class TransactionRequest {

    private ConsentId consentId;

    @Size(max = 100)
    private String userId;

    @NotNull
    private UserBankAccountId bankAccountId;

    private String bankAccountNo;

    private String bankId;

    @NotNull
    private ZonedDateTime fromDateTime;

    private ZonedDateTime toDateTime;
}
