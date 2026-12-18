package org.tradepulse.shop_service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(
        name = "user-service",
        url = "${services.user.url}"
)
public interface UserServiceClient {

    @PostMapping("/internal/auth/token-status")
    TokenStatusResponse checkTokenStatus(
            @RequestBody TokenStatusRequest request,
            @RequestHeader("X-Internal-Service-Key")
            String internalServiceKey
    );
}