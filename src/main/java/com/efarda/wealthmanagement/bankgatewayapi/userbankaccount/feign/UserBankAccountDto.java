package com.efarda.wealthmanagement.bankgatewayapi.userbankaccount.feign;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.ZonedDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserBankAccountDto {
    private String id;
    private String bankAccountNo;
    private Long balance;
    private String bankName;
    private String bankPersianName;
    private String bankCode;
    private ZonedDateTime lastApiCallTryDate;
    private String lastApiCallErrCode;
    private String lastApiCallErrText;
}
