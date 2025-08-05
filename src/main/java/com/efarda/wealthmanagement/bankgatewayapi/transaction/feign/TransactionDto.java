package com.efarda.wealthmanagement.bankgatewayapi.transaction.feign;

import lombok.Data;

@Data
public class TransactionDto {
    private String id;
    private Long debitAmount;
    private Long creditAmount;
    private Long balance;
    private String transactionDateTime;
    private String branchCode;
    private String operationTitle;
    private String sourceCard;
    private String destinationCard;
    private String transactionGregorianDateTime;
    private String bankId;
    private String bankCode;
    private String bankName;
    private String bankPersianName;
    private String accountId;
    private String accountNo;
}
