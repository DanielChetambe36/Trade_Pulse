package org.tradepulse.promotion_service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.promotion_service.PromotionSummaryResponse;
import org.tradepulse.promotion_service.PromotionService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/promotions")
@RequiredArgsConstructor
public class PromotionDiscoveryController {

    private final PromotionService promotionService;

    /*
     * ==========================================================
     * Discovery
     * ==========================================================
     */

    @GetMapping("/active")
    public ResponseEntity<List<PromotionSummaryResponse>> getActivePromotions() {

        return ResponseEntity.ok(
                promotionService.getActivePromotions()
        );
    }

    @GetMapping("/featured")
    public ResponseEntity<List<PromotionSummaryResponse>> getFeaturedPromotions() {

        return ResponseEntity.ok(
                promotionService.getFeaturedPromotions()
        );
    }

    @GetMapping("/product/{productId}")
    public ResponseEntity<List<PromotionSummaryResponse>> getPromotionsByProduct(
            @PathVariable UUID productId
    ) {

        return ResponseEntity.ok(
                promotionService.getPromotionsByProduct(productId)
        );
    }

    @GetMapping("/shop/{shopId}")
    public ResponseEntity<List<PromotionSummaryResponse>> getPromotionsByShop(
            @PathVariable UUID shopId
    ) {

        return ResponseEntity.ok(
                promotionService.getPromotionsByShop(shopId)
        );
    }

    /*
     * ==========================================================
     * Search & Filters
     * ==========================================================
     */

    @GetMapping("/search")
    public ResponseEntity<List<PromotionSummaryResponse>> searchPromotions(
            @RequestParam String keyword
    ) {

        return ResponseEntity.ok(
                promotionService.searchPromotions(keyword)
        );
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<List<PromotionSummaryResponse>> getPromotionsByCategory(
            @PathVariable String category
    ) {

        return ResponseEntity.ok(
                promotionService.getPromotionsByCategory(category)
        );
    }

    @GetMapping("/expiring")
    public ResponseEntity<List<PromotionSummaryResponse>> getExpiringPromotions() {

        return ResponseEntity.ok(
                promotionService.getExpiringPromotions()
        );
    }

}
