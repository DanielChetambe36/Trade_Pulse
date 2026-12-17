package org.tradepulse.order_service;

import org.tradepulse.order_service.ReviewRequest;
import org.tradepulse.order_service.ReviewResponse;

import java.util.UUID;

public interface ReviewService {

    ReviewResponse submitReview(
            UUID orderId,
            ReviewRequest request
    );

}
