package org.tradepulse.notification_service;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterDeviceRequest {

    @NotBlank(message = "Device token is required")
    private String deviceToken;
}
