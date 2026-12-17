package org.tradePulse.cartService;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryValidationResponse {

    private boolean available;

    private Integer availableQuantity;

    private String message;

}
