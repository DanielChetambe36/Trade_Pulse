package org.tradepulse.product_service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.multipart.MultipartFile;
import org.tradepulse.product_service.CreateProductRequest;
import org.tradepulse.product_service.ProductFilterRequest;
import org.tradepulse.product_service.UpdateProductRequest;
import org.tradepulse.product_service.*;

import java.util.List;
import java.util.UUID;

public interface ProductService {

    /* ==========================================================
       PRODUCER PRODUCT MANAGEMENT
    ========================================================== */

    ProductResponse createProduct(CreateProductRequest request);

    ProductResponse updateProduct(UUID productId,
                                  UpdateProductRequest request);

    void deleteProduct(UUID productId);

    ProductResponse publishProduct(UUID productId);

    ProductResponse archiveProduct(UUID productId);

    List<ProductImageResponse> uploadImages(UUID productId,
                                            MultipartFile[] files);

    void deleteImage(UUID productId,
                     UUID imageId);

    Page<ProductSummaryResponse> getMyProducts(Pageable pageable);

    /* ==========================================================
       PRODUCT DISCOVERY
    ========================================================== */

    Page<ProductSummaryResponse> getProducts(
            ProductFilterRequest filter,
            Pageable pageable);

    ProductResponse getProductById(UUID productId);

    List<ProductSummaryResponse> searchProducts(String keyword);

    List<ProductSummaryResponse> getFeaturedProducts();

    List<ProductSummaryResponse> getTrendingProducts();

    List<ProductSummaryResponse> getRecommendedProducts();

    List<ProductSummaryResponse> getNewArrivals();

    List<CategoryResponse> getCategories();

    List<BrandResponse> getBrands();

    List<ProductSummaryResponse> getProductsByCategory(UUID categoryId);

    List<ProductSummaryResponse> getProductsByBrand(UUID brandId);

    ProductResponse getProductByBarcode(String barcode);

    ProductResponse getProductBySku(String sku);

    List<ProductSummaryResponse> getSimilarProducts(UUID productId);

    List<ProductReviewResponse> getProductReviews(UUID productId);

    ProductRatingResponse getProductRating(UUID productId);

    List<ProductSpecificationResponse> getProductSpecifications(UUID productId);

    List<ProductImageResponse> getProductImages(UUID productId);

}
