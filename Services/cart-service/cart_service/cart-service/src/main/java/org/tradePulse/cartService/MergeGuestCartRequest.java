package org.tradePulse.cartService;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.List;

@Data
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MergeGuestCartRequest {

    @NotBlank
    private String guestToken;
    private List<AddCartItemRequest> items;

}