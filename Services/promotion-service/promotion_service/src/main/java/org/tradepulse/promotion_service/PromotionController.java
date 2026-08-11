package org.tradepulse.promotion_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.promotion_service.PromotionRequest;
import org.tradepulse.promotion_service.PromotionResponse;
import org.tradepulse.promotion_service.PromotionSummaryResponse;
import org.tradepulse.promotion_service.PromotionService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/promotions")
@RequiredArgsConstructor
public class PromotionController {

    private final PromotionService promotionService;

    /*
     * ==========================================================
     * CRUD
     * ==========================================================
     */

    @GetMapping
    public ResponseEntity<List<PromotionSummaryResponse>> getPromotions() {

        return ResponseEntity.ok(
                promotionService.getPromotions()
        );
    }

    @GetMapping("/{promotionId}")
    public ResponseEntity<PromotionResponse> getPromotion(
            @PathVariable UUID promotionId
    ) {

        return ResponseEntity.ok(
                promotionService.getPromotion(promotionId)
        );
    }

    @PostMapping
    public ResponseEntity<PromotionResponse> createPromotion(
            @Valid @RequestBody PromotionRequest request
    ) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(
                        promotionService.createPromotion(request)
                );
    }

    @PutMapping("/{promotionId}")
    public ResponseEntity<PromotionResponse> updatePromotion(
            @PathVariable UUID promotionId,
            @Valid @RequestBody PromotionRequest request
    ) {

        return ResponseEntity.ok(
                promotionService.updatePromotion(
                        promotionId,
                        request
                )
        );
    }

    @DeleteMapping("/{promotionId}")
    public ResponseEntity<Void> deletePromotion(
            @PathVariable UUID promotionId
    ) {

        promotionService.deletePromotion(promotionId);

        return ResponseEntity.noContent().build();
    }

    /*
     * ==========================================================
     * Status
     * ==========================================================
     */

    @PostMapping("/{promotionId}/activate")
    public ResponseEntity<PromotionResponse> activatePromotion(
            @PathVariable UUID promotionId
    ) {

        return ResponseEntity.ok(
                promotionService.activatePromotion(promotionId)
        );
    }

    @PostMapping("/{promotionId}/deactivate")
    public ResponseEntity<PromotionResponse> deactivatePromotion(
            @PathVariable UUID promotionId
    ) {

        return ResponseEntity.ok(
                promotionService.deactivatePromotion(promotionId)
        );
    }

}
