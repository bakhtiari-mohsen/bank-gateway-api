package com.efarda.wealthmanagement.bankgatewayapi.platformbankauth.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "platformBankAuthFeignClient", url = "${bank-gateway.service.base-url}")
public interface PlatformBankAuthFeignClient {
    @PostMapping("/v1/bank-authorization/redirect-to-consent")
    ResponseEntity<String> redirectToConsentPage(@RequestHeader("Authorization") String token, @RequestBody PlatformBankAuthRequest platformBankAuthRequest);

    @GetMapping("/v1/bank-authorization/consent-callback")
    ResponseEntity<Void> getAuthorizationCode(@RequestParam("code") String authorizationCode, @RequestParam("state") String consentId);
}
