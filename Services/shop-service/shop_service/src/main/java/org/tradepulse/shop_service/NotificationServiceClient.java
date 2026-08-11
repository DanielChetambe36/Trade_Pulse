package org.tradepulse.shop_service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "notification-service",
        configuration = FeignConfig.class
)
public interface NotificationServiceClient {

    @PostMapping("/api/v1/notifications/email")
    void sendEmail(
            @RequestBody EmailRequest request
    );

    @PostMapping("/api/v1/notifications/sms")
    void sendSms(
            @RequestBody SmsRequest request
    );

}