package org.tradepulse.courier_service;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class NotificationResponse {

    private String title;

    private String message;

    private String eventType;

    private boolean read;

}
