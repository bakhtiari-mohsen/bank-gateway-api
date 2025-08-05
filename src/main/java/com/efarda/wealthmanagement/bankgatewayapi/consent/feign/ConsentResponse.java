package com.efarda.wealthmanagement.bankgatewayapi.consent.feign;

import lombok.Data;

@Data
public class ConsentResponse {
    private String id;
    private String consentStatus;
    private String userId;
    private String platformBankId;
}
