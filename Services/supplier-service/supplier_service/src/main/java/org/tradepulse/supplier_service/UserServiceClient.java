package org.tradepulse.supplier_service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@FeignClient(
        name = "user-service",
        url = "${services.user-service.url}",
        configuration = FeignClientConfig.class
)
public interface UserServiceClient {

    @GetMapping("/users/{userId}")
    UserResponse getUser(
            @PathVariable UUID userId
    );


    @GetMapping("/users/email")
    UserResponse getUserByEmail(
            @RequestParam String email
    );


    @PostMapping("/users/{userId}/roles/{role}")
    void assignRole(
            @PathVariable UUID userId,
            @PathVariable String role
    );


    record UserResponse(
            UUID id,
            String firstName,
            String lastName,
            String email,
            String phoneNumber,
            Boolean active
    ) {}
}