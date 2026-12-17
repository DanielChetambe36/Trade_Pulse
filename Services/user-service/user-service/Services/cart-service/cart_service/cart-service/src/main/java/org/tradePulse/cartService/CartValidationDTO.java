package org.tradePulse.cartService;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CartValidationDTO {

    private Boolean valid;

    private List<CartValidationItemDTO> items;

}
