package org.tradepulse.product_details;

import lombok.*;
import java.util.List;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductDetailResponse {

    private ProductResponse product;

    private StockResponse stock;

    private List<ReviewResponse> reviews;

    private List<VariantResponse> variants;

    private List<SellerResponse> sellers;

    private List<RelatedProductResponse> relatedProducts;

    private List<RelatedProductResponse> frequentlyBoughtTogether;
}