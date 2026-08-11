package org.tradepulse.order_service;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/orders/{orderId}/review")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    @PostMapping
    public ReviewResponse submit(
            @PathVariable UUID orderId,
            @RequestBody ReviewRequest request
    ) {
        return reviewService.submitReview(
                orderId,
                request
        );
    }

}
