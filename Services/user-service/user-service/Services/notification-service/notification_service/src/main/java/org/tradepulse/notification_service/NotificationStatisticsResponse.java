package org.tradepulse.notification_service;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationStatisticsResponse {

    private long total;

    private long unread;

    private long read;

    private long today;

    private long thisWeek;
}
