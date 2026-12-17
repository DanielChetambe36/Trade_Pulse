package org.tradepulse.order_service;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewRequest {

    @Min(1)
    @Max(5)
    private Integer overallRating;

    @Min(1)
    @Max(5)
    private Integer deliveryRating;

    @Min(1)
    @Max(5)
    private Integer packagingRating;

    @Min(1)
    @Max(5)
    private Integer courierRating;

    private String comment;

}
