package com.efarda.wealthmanagement.bankgatewayapi.platformbankauth.feign;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PlatformBankAuthRequest {
    @NotNull
    private String userId;

    @NotNull
    private String platformBankId;

    @NotNull
    private String callbackUrl;
}
