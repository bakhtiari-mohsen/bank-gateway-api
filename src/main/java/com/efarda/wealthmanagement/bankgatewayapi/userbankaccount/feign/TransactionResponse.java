package com.efarda.wealthmanagement.bankgatewayapi.userbankaccount.feign;

import lombok.Data;

@Data
public class TransactionResponse {
    private String id;
    private Long debitAmount;
    private Long creditAmount;
    private Long balance;
    private String transactionDateTime;
    private String branchCode;
    private String operationTitle;
    private String transactionGregorianDateTime;
}
