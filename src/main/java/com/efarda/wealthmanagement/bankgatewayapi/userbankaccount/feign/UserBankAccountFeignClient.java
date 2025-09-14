package com.efarda.wealthmanagement.bankgatewayapi.userbankaccount.feign;

import com.efarda.wealthmanagement.bankgatewayapi.valueobject.ConsentId;
import com.efarda.wealthmanagement.bankgatewayapi.valueobject.UserBankAccountId;
import com.efarda.wealthmanagement.common.valueobject.AccountId;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "userBankAccountFeignClient", url = "${bank-gateway.service.base-url}")
public interface UserBankAccountFeignClient {
    @GetMapping("/v1/user-bank-account/list")
    BankAccountWithTransactionsResponse getUserBankAccounts(@RequestHeader("Authorization") String authorization,
                                                            @RequestParam(value = "consentId", required = false) ConsentId consentId,
                                                            @RequestParam("userId") AccountId accountId);

    @PatchMapping("/v1/user-bank-account/deactivate/{bankAccountId}/{userId}")
    ResponseEntity<Void> revokeUserBankAccount(@RequestHeader("Authorization") String authorization,
                                               @PathVariable("bankAccountId") UserBankAccountId userBankAccountId,
                                               @PathVariable("userId") String userId);
}
