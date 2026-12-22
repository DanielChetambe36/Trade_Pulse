package org.tradePulse.cartService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.*;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MergeGuestCartRequest {

    @NotBlank(message = "Guest token is required")
    private String guestToken;

    @NotEmpty(message = "Cart must contain at least one item")
    private List<@Valid AddCartItemRequest> items;
}