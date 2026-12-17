package org.tradepulse.product_details;

import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StockResponse {

    private Integer quantity;

    private Boolean inStock;

    private String availability;
}
