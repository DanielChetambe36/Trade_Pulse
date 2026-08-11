package org.tradePulse.cartService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class InventoryIntegrationServiceImpl
        implements InventoryIntegrationService {

    private final InventoryClient inventoryClient;

    @Override
    public void validateAvailability(UUID productId, Integer quantity) {

        InventoryValidationResponse response =
                inventoryClient.validateInventory(
                        InventoryValidationRequest.builder()
                                .productId(productId)
                                .quantity(quantity)
                                .build()
                );

        if (!response.isAvailable()) {
            throw new InsufficientStockException(
                    "Only " + response.getAvailableQuantity() + " items available."
            );
        }
    }

    @Override
    public CartValidationDTO validateCart(Cart cart) {

        List<CartValidationItemDTO> items = new ArrayList<>();
        boolean valid = true;

        for (CartItem item : cart.getItems()) {

            InventoryValidationResponse response =
                    inventoryClient.validateInventory(
                            InventoryValidationRequest.builder()
                                    .productId(item.getProductId())
                                    .quantity(item.getQuantity())
                                    .build()
                    );

            CartValidationItemDTO dto = CartValidationItemDTO.builder()
                    .productId(item.getProductId())
                    .productName(item.getProductName())
                    .requestedQuantity(item.getQuantity())
                    .availableQuantity(response.getAvailableQuantity())
                    .available(response.isAvailable())
                    .build();

            items.add(dto);

            if (!response.isAvailable()) {
                valid = false;
            }
        }

        return CartValidationDTO.builder()
                .valid(valid)
                .items(items)
                .build();
    }

}
