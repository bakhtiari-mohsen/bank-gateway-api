package com.efarda.wealthmanagement.bankgatewayapi.userbankaccount.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "userBankAccountFeignClient", url = "${bank-gateway.service.base-url}")
public interface UserBankAccountFeignClient {
    @GetMapping("/v1/user-bank-account/list")
    ResponseEntity<List<UserBankAccountDto>> getUserBankAccounts(@RequestHeader("Authorization") String authorization,
                                                                 @RequestParam(value = "consentId", required = false) String consentId,
                                                                 @RequestParam("userId") String userId);

    @PatchMapping("/v1/user-bank-account/deactivate/{bankAccountId}")
    ResponseEntity<Void> revokeUserBankAccount(@RequestHeader("Authorization") String authorization,
                                               @PathVariable("bankAccountId") String bankAccountId);
}
