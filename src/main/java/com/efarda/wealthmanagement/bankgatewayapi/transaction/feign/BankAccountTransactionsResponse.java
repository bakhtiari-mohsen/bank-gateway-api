package com.efarda.wealthmanagement.bankgatewayapi.transaction.feign;

import com.efarda.wealthmanagement.bankgatewayapi.enums.ConsentStatus;
import com.efarda.wealthmanagement.bankgatewayapi.valueobject.UserBankAccountId;
import lombok.Data;

import java.util.List;

@Data
public class BankAccountTransactionsResponse {
    private UserBankAccountId bankAccountId;
    private Long balance;
    private ConsentStatus consentStatus;
    private List<TransactionDto> transactions;
}
