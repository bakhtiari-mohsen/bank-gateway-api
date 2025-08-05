package com.efarda.wealthmanagement.bankgatewayapi.transaction.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.cloud.openfeign.SpringQueryMap;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "transactionFeignClient", url = "${bank-gateway.service.base-url}")
public interface TransactionFeignClient {
    @GetMapping("/v1/transaction/list")
    ResponseEntity<BankAccountTransactionsResponse> getTransactions(@SpringQueryMap TransactionRequest transactionRequest);
}
