package com.efarda.wealthmanagement.bankgatewayapi.platformbankauth.feign;

import com.efarda.wealthmanagement.common.valueobject.AccountId;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PlatformBankAuthRequest {
    @NotNull
    private AccountId userId;

    @NotNull
    private String platformBankId;

    @NotNull
    private String redirectUrl;
}
