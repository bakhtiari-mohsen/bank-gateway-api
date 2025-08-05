package com.efarda.wealthmanagement.bankgatewayapi.platformbank.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@FeignClient(name = "platformBankFeignClient", url = "${bank-gateway.service.base-url}")
public interface PlatformBankFeignClient {
    @GetMapping("/v1/customer/platform-bank/active")
    ResponseEntity<List<PlatformBankResponse>> activePlatformBanks();
}
