package com.efarda.wealthmanagement.bankgatewayapi.platformbank.feign;

import lombok.Data;

@Data
public class PlatformBankResponse {
    private String id;
    private String bankName;
    private String bankPersianName;
    private String platformName;
    private String bankCode;
}
