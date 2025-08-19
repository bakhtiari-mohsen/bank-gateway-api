package com.efarda.wealthmanagement.bankgatewayapi.userbankaccount.feign;

import com.efarda.wealthmanagement.bankgatewayapi.valueobject.UserBankAccountId;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.ZonedDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BankAccountResponse {
    private UserBankAccountId id;
    private String bankAccountNo;
    private Long balance;
    private String bankName;
    private String bankPersianName;
    private String bankCode;
    private ZonedDateTime lastApiCallTryDate;
    private String lastApiCallErrCode;
    private String lastApiCallErrText;
    private List<TransactionResponse> transactions;
}
