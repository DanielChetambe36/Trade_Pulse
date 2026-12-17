package org.tradepulse.courier_service;

import jakarta.persistence.*;
import lombok.*;
import org.tradepulse.courier_service.enums.NotificationStatus;

@Entity
@Table(name = "courier_notifications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourierNotification extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "courier_id")
    private Courier courier;

    @Column(nullable = false)
    private String title;

    @Column(length = 3000)
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private NotificationStatus status;

    private String eventType;

    private String referenceId;
}
