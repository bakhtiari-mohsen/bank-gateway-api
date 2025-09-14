package com.efarda.wealthmanagement.bankgatewayapi.consent.feign;

import com.efarda.wealthmanagement.common.valueobject.AccountId;
import lombok.Data;

@Data
public class ConsentResponse {
    private String id;
    private String consentStatus;
    private AccountId userId;
    private String platformBankId;
}
