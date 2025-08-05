package com.efarda.wealthmanagement.bankgatewayapi.consent.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "consentFeignClient", url = "${bank-gateway.service.base-url}")
public interface ConsentFeignClient {
    @GetMapping("/v1/consent/{id}")
    ResponseEntity<ConsentResponse> getConsent(@PathVariable("id") String id);
}
