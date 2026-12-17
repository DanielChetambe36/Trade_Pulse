package org.tradepulse.supplier_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.supplier_service.CreateSupplyOfferRequest;
import org.tradepulse.supplier_service.SupplyOfferResponse;
import org.tradepulse.supplier_service.UpdateSupplyOfferRequest;
import org.tradepulse.supplier_service.SupplyOfferService;

import java.util.UUID;

@RestController
@RequestMapping("/suppliers/{supplierId}/offers")
@RequiredArgsConstructor
public class SupplyOfferController {

    private final SupplyOfferService offerService;


    /*
     * ==========================================================
     * CREATE
     * ==========================================================
     */

    @PostMapping
    public ResponseEntity<SupplyOfferResponse> createOffer(

            @PathVariable UUID supplierId,

            @Valid
            @RequestBody
            CreateSupplyOfferRequest request
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        offerService.createOffer(
                                supplierId,
                                request
                        )
                );
    }


    /*
     * ==========================================================
     * GET SUPPLIER OFFERS
     * ==========================================================
     */

    @GetMapping
    public ResponseEntity<Page<SupplyOfferResponse>>
    getSupplierOffers(

            @PathVariable UUID supplierId,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "20")
            int size
    ) {

        Pageable pageable =
                PageRequest.of(
                        Math.max(page, 0),
                        Math.min(
                                Math.max(size, 1),
                                100
                        ),
                        Sort.by(
                                Sort.Direction.DESC,
                                "createdAt"
                        )
                );

        return ResponseEntity.ok(
                offerService.getSupplierOffers(
                        supplierId,
                        pageable
                )
        );
    }


    /*
     * ==========================================================
     * GET ONE
     * ==========================================================
     */

    @GetMapping("/{offerId}")
    public ResponseEntity<SupplyOfferResponse>
    getOffer(
            @PathVariable UUID offerId
    ) {

        return ResponseEntity.ok(
                offerService.getOffer(
                        offerId
                )
        );
    }


    /*
     * ==========================================================
     * UPDATE
     * ==========================================================
     */

    @PutMapping("/{offerId}")
    public ResponseEntity<SupplyOfferResponse>
    updateOffer(

            @PathVariable UUID supplierId,

            @PathVariable UUID offerId,

            @Valid
            @RequestBody
            UpdateSupplyOfferRequest request
    ) {

        return ResponseEntity.ok(
                offerService.updateOffer(
                        supplierId,
                        offerId,
                        request
                )
        );
    }


    /*
     * ==========================================================
     * PUBLISH
     * ==========================================================
     */

    @PatchMapping("/{offerId}/publish")
    public ResponseEntity<SupplyOfferResponse>
    publishOffer(

            @PathVariable UUID supplierId,

            @PathVariable UUID offerId
    ) {

        return ResponseEntity.ok(
                offerService.publishOffer(
                        supplierId,
                        offerId
                )
        );
    }


    /*
     * ==========================================================
     * PAUSE
     * ==========================================================
     */

    @PatchMapping("/{offerId}/pause")
    public ResponseEntity<SupplyOfferResponse>
    pauseOffer(

            @PathVariable UUID supplierId,

            @PathVariable UUID offerId
    ) {

        return ResponseEntity.ok(
                offerService.pauseOffer(
                        supplierId,
                        offerId
                )
        );
    }


    /*
     * ==========================================================
     * DISCONTINUE
     * ==========================================================
     */

    @PatchMapping("/{offerId}/discontinue")
    public ResponseEntity<SupplyOfferResponse>
    discontinueOffer(

            @PathVariable UUID supplierId,

            @PathVariable UUID offerId
    ) {

        return ResponseEntity.ok(
                offerService.discontinueOffer(
                        supplierId,
                        offerId
                )
        );
    }


    /*
     * ==========================================================
     * DELETE
     * ==========================================================
     */

    @DeleteMapping("/{offerId}")
    public ResponseEntity<Void> deleteOffer(

            @PathVariable UUID supplierId,

            @PathVariable UUID offerId
    ) {

        offerService.deleteOffer(
                supplierId,
                offerId
        );

        return ResponseEntity
                .noContent()
                .build();
    }
}
