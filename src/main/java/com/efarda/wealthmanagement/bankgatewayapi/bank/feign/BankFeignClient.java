package com.efarda.wealthmanagement.bankgatewayapi.bank.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "bankFeignClient", url = "${bank-gateway.service.base-url}")
public interface BankFeignClient {
    @GetMapping("/v1/bank/active-banks")
    ResponseEntity<List<BankResponse>> getActiveBanks();
}
