package org.tradepulse.product_details;

import lombok.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReviewResponse {

    private UUID id;

    private UUID customerId;

    private String customerName;

    private Integer rating;

    private String comment;

    private LocalDateTime createdAt;
}
