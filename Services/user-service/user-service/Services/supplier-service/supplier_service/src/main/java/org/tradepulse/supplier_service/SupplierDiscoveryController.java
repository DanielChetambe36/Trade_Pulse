package org.tradepulse.supplier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.supplier_service.supplierSupplierSummaryResponse;
import org.tradepulse.supplier_service.ProductSupplierResponse;
import org.tradepulse.supplier_service.SupplyOfferResponse;
import org.tradepulse.supplier_service.SupplierDiscoveryService;
import org.tradepulse.supplier_service.SupplierShopResponse;

import java.util.UUID;

@RestController
@RequestMapping("/suppliers")
@RequiredArgsConstructor
public class SupplierDiscoveryController {

    private final SupplierDiscoveryService discoveryService;


    /*
     * ==========================================================
     * DISCOVER SUPPLIERS
     * ==========================================================
     */

    @GetMapping
    public ResponseEntity<Page<SupplierSummaryResponse>>
    getSuppliers(

            @RequestParam(required = false)
            String query,

            @RequestParam(required = false)
            String city,

            @RequestParam(required = false)
            String country,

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
                                Sort.Direction.ASC,
                                "businessName"
                        )
                );

        if (city != null && !city.isBlank()) {

            return ResponseEntity.ok(
                    discoveryService
                            .getSuppliersByCity(
                                    city,
                                    pageable
                            )
            );
        }

        if (country != null && !country.isBlank()) {

            return ResponseEntity.ok(
                    discoveryService
                            .getSuppliersByCountry(
                                    country,
                                    pageable
                            )
            );
        }

        return ResponseEntity.ok(
                discoveryService.searchSuppliers(
                        query,
                        pageable
                )
        );
    }


    /*
     * ==========================================================
     * VERIFIED SUPPLIERS
     * ==========================================================
     */

    @GetMapping("/verified")
    public ResponseEntity<Page<SupplierSummaryResponse>>
    getVerifiedSuppliers(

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
                        )
                );

        return ResponseEntity.ok(
                discoveryService
                        .getVerifiedSuppliers(
                                pageable
                        )
        );
    }


    /*
     * ==========================================================
     * SUPPLIERS FOR PRODUCT
     *
     * GET /suppliers/products/{productId}
     * ==========================================================
     */

    @GetMapping("/products/{productId}")
    public ResponseEntity<Page<ProductSupplierResponse>>
    getSuppliersForProduct(

            @PathVariable UUID productId,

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
                                Sort.Direction.ASC,
                                "wholesalePrice"
                        )
                );

        return ResponseEntity.ok(
                discoveryService
                        .getSuppliersForProduct(
                                productId,
                                pageable
                        )
        );
    }


    /*
     * ==========================================================
     * SUPPLIERS FOR PRODUCT + QUANTITY
     *
     * GET
     * /suppliers/products/{productId}/availability
     * ==========================================================
     */

    @GetMapping(
            "/products/{productId}/availability"
    )
    public ResponseEntity<
            Page<ProductSupplierResponse>
            >
    getSuppliersForProductQuantity(

            @PathVariable UUID productId,

            @RequestParam Integer quantity,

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
                                Sort.Direction.ASC,
                                "wholesalePrice"
                        )
                );

        return ResponseEntity.ok(
                discoveryService
                        .getSuppliersForProductQuantity(
                                productId,
                                quantity,
                                pageable
                        )
        );
    }


    /*
     * ==========================================================
     * SUPPLIER'S ACTIVE PRODUCTS
     *
     * GET /suppliers/{supplierId}/offers
     * ==========================================================
     */

    @GetMapping("/{supplierId}/offers")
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
                        )
                );

        return ResponseEntity.ok(
                discoveryService
                        .getSupplierOffers(
                                supplierId,
                                pageable
                        )
                        .map(
                                offer -> SupplyOfferResponse.builder()
                                        .id(offer.getId())
                                        .supplierId(
                                                offer.getSupplierId()
                                        )
                                        .productId(
                                                offer.getProductId()
                                        )
                                        .supplierSku(
                                                offer.getSupplierSku()
                                        )
                                        .wholesalePrice(
                                                offer.getWholesalePrice()
                                        )
                                        .currency(
                                                offer.getCurrency()
                                        )
                                        .minimumOrderQuantity(
                                                offer.getMinimumOrderQuantity()
                                        )
                                        .maximumOrderQuantity(
                                                offer.getMaximumOrderQuantity()
                                        )
                                        .availableQuantity(
                                                offer.getAvailableQuantity()
                                        )
                                        .leadTimeDays(
                                                offer.getLeadTimeDays()
                                        )
                                        .availableForOrder(
                                                offer.getAvailableForOrder()
                                        )
                                        .status(
                                                offer.getStatus()
                                        )
                                        .supplierNotes(
                                                offer.getSupplierNotes()
                                        )
                                        .validFrom(
                                                offer.getValidFrom()
                                        )
                                        .validUntil(
                                                offer.getValidUntil()
                                        )
                                        .createdAt(
                                                offer.getCreatedAt()
                                        )
                                        .updatedAt(
                                                offer.getUpdatedAt()
                                        )
                                        .build()
                        )
        );
    }


    /*
     * ==========================================================
     * SHOP SUPPLIERS
     *
     * GET /suppliers/shops/{shopId}
     * ==========================================================
     */
    @GetMapping("/shops/{shopId}")
    public ResponseEntity<Page<SupplierShopResponse>>
    getShopSuppliers(

            @PathVariable UUID shopId,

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
                        )
                );

        return ResponseEntity.ok(
                discoveryService.getShopSuppliers(
                        shopId,
                        pageable
                )
        );
    }

}