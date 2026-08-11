package org.tradepulse.payment_service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.tradepulse.payment_service.UserResponse;

@Component
@RequiredArgsConstructor
public class UserClient {

    private final RestClient restClient;

    @Value("${services.user.url}")
    private String userServiceUrl;

    public UserResponse getCurrentUser() {

        return restClient.get()
                .uri(userServiceUrl + "/users/me")
                .retrieve()
                .body(UserResponse.class);
    }
}
