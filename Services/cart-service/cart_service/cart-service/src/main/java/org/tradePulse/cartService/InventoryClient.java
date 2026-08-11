package org.tradePulse.cartService;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import org.tradePulse.cartService.InventoryValidationRequest;
import org.tradePulse.cartService.InventoryValidationResponse;

@FeignClient(
        name = "inventory-service",
        path = "/inventory"
)
public interface InventoryClient {

    @PostMapping("/validate")
    InventoryValidationResponse validateInventory(
            @RequestBody InventoryValidationRequest request
    );

}
