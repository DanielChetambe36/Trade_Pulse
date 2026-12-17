package org.tradePulse.cartService;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartValidationItemDTO {

    private UUID productId;

    private String productName;

    private Integer requestedQuantity;

    private Integer availableQuantity;

    private boolean available;

}
