package org.tradepulse.order_service;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewResponse {

    private UUID id;

    private Integer overallRating;

    private String comment;

    private LocalDateTime createdAt;

}
