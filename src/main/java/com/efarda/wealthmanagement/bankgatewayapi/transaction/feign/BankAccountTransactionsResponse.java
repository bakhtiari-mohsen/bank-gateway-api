package com.efarda.wealthmanagement.bankgatewayapi.transaction.feign;

import com.efarda.wealthmanagement.bankgatewayapi.enums.ConsentStatus;
import lombok.Data;

import java.util.List;

@Data
public class BankAccountTransactionsResponse {
    private String bankAccountId;
    private Long balance;
    private ConsentStatus consentStatus;
    private List<TransactionDto> transactions;
}
