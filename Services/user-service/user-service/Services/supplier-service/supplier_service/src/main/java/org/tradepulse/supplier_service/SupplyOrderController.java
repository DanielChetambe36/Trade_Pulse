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
import org.tradepulse.supplier_service.CreateSupplyOrderRequest;
import org.tradepulse.supplier_service.SupplyOrderResponse;
import org.tradepulse.supplier_service.SupplyOrderService;

import java.util.UUID;

@RestController
@RequestMapping("/supply-orders")
@RequiredArgsConstructor
public class SupplyOrderController {

    private final SupplyOrderService supplyOrderService;


    @PostMapping
    public ResponseEntity<SupplyOrderResponse> createOrder(
            @Valid
            @RequestBody
            CreateSupplyOrderRequest request
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        supplyOrderService.createOrder(
                                request
                        )
                );
    }


    @GetMapping("/{orderId}")
    public ResponseEntity<SupplyOrderResponse> getOrder(
            @PathVariable UUID orderId
    ) {

        return ResponseEntity.ok(
                supplyOrderService.getOrder(
                        orderId
                )
        );
    }


    @GetMapping("/supplier/{supplierId}")
    public ResponseEntity<Page<SupplyOrderResponse>>
    getSupplierOrders(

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
                supplyOrderService.getSupplierOrders(
                        supplierId,
                        pageable
                )
        );
    }


    @GetMapping("/shop/{shopId}")
    public ResponseEntity<Page<SupplyOrderResponse>>
    getShopOrders(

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
                        ),
                        Sort.by(
                                Sort.Direction.DESC,
                                "createdAt"
                        )
                );

        return ResponseEntity.ok(
                supplyOrderService.getShopOrders(
                        shopId,
                        pageable
                )
        );
    }


    @PatchMapping("/{orderId}/confirm")
    public ResponseEntity<SupplyOrderResponse>
    confirmOrder(
            @PathVariable UUID orderId
    ) {

        return ResponseEntity.ok(
                supplyOrderService.confirmOrder(
                        orderId
                )
        );
    }


    @PatchMapping("/{orderId}/reject")
    public ResponseEntity<SupplyOrderResponse>
    rejectOrder(
            @PathVariable UUID orderId
    ) {

        return ResponseEntity.ok(
                supplyOrderService.rejectOrder(
                        orderId
                )
        );
    }


    @PatchMapping("/{orderId}/process")
    public ResponseEntity<SupplyOrderResponse>
    processOrder(
            @PathVariable UUID orderId
    ) {

        return ResponseEntity.ok(
                supplyOrderService.processOrder(
                        orderId
                )
        );
    }


    @PatchMapping("/{orderId}/ship")
    public ResponseEntity<SupplyOrderResponse>
    shipOrder(
            @PathVariable UUID orderId
    ) {

        return ResponseEntity.ok(
                supplyOrderService.shipOrder(
                        orderId
                )
        );
    }


    @PatchMapping("/{orderId}/deliver")
    public ResponseEntity<SupplyOrderResponse>
    deliverOrder(
            @PathVariable UUID orderId
    ) {

        return ResponseEntity.ok(
                supplyOrderService.deliverOrder(
                        orderId
                )
        );
    }


    @PatchMapping("/{orderId}/complete")
    public ResponseEntity<SupplyOrderResponse>
    completeOrder(
            @PathVariable UUID orderId
    ) {

        return ResponseEntity.ok(
                supplyOrderService.completeOrder(
                        orderId
                )
        );
    }


    @PatchMapping("/{orderId}/cancel")
    public ResponseEntity<SupplyOrderResponse>
    cancelOrder(
            @PathVariable UUID orderId
    ) {

        return ResponseEntity.ok(
                supplyOrderService.cancelOrder(
                        orderId
                )
        );
    }
}
