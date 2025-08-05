package com.efarda.wealthmanagement.bankgatewayapi.enums;

import lombok.Getter;

@Getter
public enum ConsentStatus {
    NEW,
    ACCOUNT_ALLOWED,
    REVOKED,
    SUCCESS;
}
