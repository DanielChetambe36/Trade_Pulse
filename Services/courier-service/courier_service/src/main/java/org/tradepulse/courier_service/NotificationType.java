package org.tradepulse.courier_service;

@Entity
public class Notification {

    @Id
    private UUID id;

    private UUID courierId;

    private String title;

    private String message;

    private NotificationType type;

    private Boolean read;

    private LocalDateTime createdAt;

    private LocalDateTime readAt;

}
