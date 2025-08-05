package com.efarda.wealthmanagement.bankgatewayapi.bank.feign;

import lombok.Data;

@Data
public class BankResponse {
    private String id;
    private String name;
    private String code;
}
