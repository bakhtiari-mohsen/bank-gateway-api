package com.efarda.wealthmanagement.bankgatewayapi.userbankaccount.feign;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class BankAccountWithTransactionsResponse {
    List<BankAccountResponse> bankAccounts;
}
