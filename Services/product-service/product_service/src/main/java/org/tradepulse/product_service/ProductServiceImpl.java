package org.tradepulse.product_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.tradepulse.product_service.ProductStatus;
import org.tradepulse.product_service.ProductMapper;
import org.tradepulse.product_service.ProductService;
import org.tradepulse.product_service.ProductSpecification;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;
    private final ProductImageRepository productImageRepository;
    private final ProductReviewRepository productReviewRepository;
    private final ProductSpecificationRepository productSpecificationRepository;

    private final ProductMapper mapper;

        /* ==========================================================
       HELPERS
    ========================================================== */

    private Product findProduct(UUID id) {

        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found: " + id
                        ));
    }

    private Category findCategory(UUID id) {

        return categoryRepository.findById(id)
                .orElseThrow(CategoryNotFoundException::new);
    }

    private Brand findBrand(UUID id) {

        return brandRepository.findById(id)
                .orElseThrow(BrandNotFoundException::new);
    }

    @Override
    public ProductResponse createProduct(CreateProductRequest request) {

        if (productRepository.existsBySku(request.getSku())) {
            throw new DuplicateSkuException();
        }

        if (request.getBarcode() != null &&
                productRepository.existsByBarcode(request.getBarcode())) {

            throw new DuplicateBarcodeException();
        }

        Category category = findCategory(request.getCategoryId());
        Brand brand = findBrand(request.getBrandId());

        Product product = Product.builder()

                // TODO
                // Replace with authenticated producer ID
                .producerId(getAuthenticatedProducerId())

                .name(request.getName())
                .description(request.getDescription())
                .sku(request.getSku())
                .barcode(request.getBarcode())

                .category(category)
                .brand(brand)

                .price(request.getPrice())

                .stockQuantity(request.getStockQuantity())

                .weight(request.getWeight())

                .unit(request.getUnit())

                .status(ProductStatus.DRAFT)

                .featured(false)
                .recommended(false)
                .trending(false)

                .averageRating(0.0)
                .totalReviews(0L)
                .totalSales(0L)

                .build();

        product = productRepository.save(product);

        return mapper.toResponse(product);
    }

    @Override
    public ProductResponse updateProduct(
            UUID productId,
            UpdateProductRequest request) {

        Product product = findProductForProducer(productId);

        if (request.getName() != null)
            product.setName(request.getName());

        if (request.getDescription() != null)
            product.setDescription(request.getDescription());

        if (request.getCategoryId() != null)
            product.setCategory(
                    findCategory(request.getCategoryId())
            );

        if (request.getBrandId() != null)
            product.setBrand(
                    findBrand(request.getBrandId())
            );

        if (request.getPrice() != null)
            product.setPrice(request.getPrice());

        if (request.getStockQuantity() != null)
            product.setStockQuantity(request.getStockQuantity());

        if (request.getWeight() != null)
            product.setWeight(request.getWeight());

        if (request.getUnit() != null)
            product.setUnit(request.getUnit());

        return mapper.toResponse(
                productRepository.save(product)
        );
    }

    @Override
    public void deleteProduct(UUID productId) {

        Product product = findProduct(productId);

        productRepository.delete(product);
    }

    @Override
    public ProductResponse publishProduct(UUID productId) {

        Product product = findProductForProducer(productId);

        product.setStatus(ProductStatus.PUBLISHED);

        return mapper.toResponse(
                productRepository.save(product)
        );
    }

    @Override
    public ProductResponse archiveProduct(UUID productId) {

        Product product = findProductForProducer(productId);

        product.setStatus(ProductStatus.ARCHIVED);

        return mapper.toResponse(
                productRepository.save(product)
        );
    }

    @Override
    public List<ProductImageResponse> uploadImages(
            UUID productId,
            MultipartFile[] files) {

        Product product = findProductForProducer(productId);

        int displayOrder =
                productImageRepository.findByProduct(product).size();

        for (MultipartFile file : files) {

            /*
             * Temporary implementation.
             *
             * Replace later with:
             *
             * - Local Storage
             * - AWS S3
             * - MinIO
             */

            String imageUrl =
                    "/uploads/" + file.getOriginalFilename();

            ProductImage image = ProductImage.builder()
                    .product(product)
                    .imageUrl(imageUrl)
                    .primaryImage(displayOrder == 0)
                    .displayOrder(displayOrder++)
                    .build();

            productImageRepository.save(image);
        }

        return mapper.toImageList(
                productImageRepository.findByProductOrderByDisplayOrderAsc(product)
        );
    }

    @Override
    public void deleteImage(
            UUID productId,
            UUID imageId) {

        Product product = findProductForProducer(productId);

        ProductImage image =
                productImageRepository.findById(imageId)
                        .orElseThrow(() ->
                                new RuntimeException("Image not found."));

        if (!image.getProduct().getId().equals(product.getId())) {

            throw new RuntimeException(
                    "Image does not belong to this product.");
        }

        productImageRepository.delete(image);

    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductImageResponse> getProductImages(
            UUID productId) {

        Product product = findProduct(productId);

        return mapper.toImageList(

                productImageRepository
                        .findByProductOrderByDisplayOrderAsc(product)

        );

    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductSummaryResponse> getMyProducts(
            Pageable pageable) {

        /*
         * TODO
         * Replace with authenticated producer ID from JWT.
         */
        UUID producerId = getAuthenticatedProducerId();

        Page<Product> products =
                productRepository.findByProducerId(
                        producerId,
                        pageable
                );

        return products.map(mapper::toSummary);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ProductSummaryResponse> getProducts(
            ProductFilterRequest filter,
            Pageable pageable) {

        Page<Product> products =
                productRepository.findAll(

                        ProductFilterSpecification.filter(filter),

                        pageable

                );

        return products.map(mapper::toSummary);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductById(
            UUID productId) {

        Product product = findProduct(productId);

        return mapper.toResponse(product);

    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductSummaryResponse> searchProducts(
            String keyword) {

        List<Product> products =
                productRepository.searchProducts(keyword, ProductStatus.PUBLISHED );

        return mapper.toSummaryList(products);

    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductSummaryResponse> getFeaturedProducts() {

        return mapper.toSummaryList(

                productRepository.findByFeaturedTrue()

        );

    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductSummaryResponse> getTrendingProducts() {

        return mapper.toSummaryList(

                productRepository.findByTrendingTrue()

        );

    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductSummaryResponse> getRecommendedProducts() {

        return mapper.toSummaryList(

                productRepository.findByRecommendedTrue()

        );

    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductSummaryResponse> getNewArrivals() {

        return mapper.toSummaryList(

                productRepository.findTop20ByOrderByCreatedAtDesc()

        );

    }

    @Override
    @Transactional(readOnly = true)
    public List<CategoryResponse> getCategories() {

        return mapper.toCategoryList(
                categoryRepository.findAll()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<BrandResponse> getBrands() {

        return mapper.toBrandList(
                brandRepository.findAll()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductSummaryResponse> getProductsByCategory(
            UUID categoryId) {

        Category category = categoryRepository.findById(categoryId)
                .orElseThrow(CategoryNotFoundException::new);

        return mapper.toSummaryList(
                productRepository.findTop20ByCategory(category)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductSummaryResponse> getProductsByBrand(
            UUID brandId) {

        Brand brand = brandRepository.findById(brandId)
                .orElseThrow(BrandNotFoundException::new);

        return mapper.toSummaryList(
                productRepository.findTop20ByBrand(brand)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductByBarcode(
            String barcode) {

        Product product = productRepository.findByBarcode(barcode)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with barcode: " + barcode
                        ));

        return mapper.toResponse(product);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getProductBySku(
            String sku) {

        Product product = productRepository.findBySku(sku)
                .orElseThrow(() ->
                        new ProductNotFoundException(
                                "Product not found with SKU: " + sku
                        ));

        return mapper.toResponse(product);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductSummaryResponse> getSimilarProducts(
            UUID productId) {

        Product product = findProduct(productId);

        List<Product> similarProducts = productRepository
                .findTop20ByCategory(product.getCategory())
                .stream()
                .filter(p -> !p.getId().equals(productId))
                .limit(10)
                .toList();

        return mapper.toSummaryList(similarProducts);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductReviewResponse> getProductReviews(
            UUID productId) {

        Product product = findProduct(productId);

        return mapper.toReviewList(

                productReviewRepository
                        .findByProductOrderByCreatedAtDesc(product)

        );

    }

    @Override
    @Transactional(readOnly = true)
    public ProductRatingResponse getProductRating(
            UUID productId) {

        Product product = findProduct(productId);

        Double average =
                productReviewRepository.getAverageRating(product);

        long total =
                productReviewRepository.countByProduct(product);

        return ProductRatingResponse.builder()
                .averageRating(average)
                .totalReviews((int) total)
                .build();

    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductSpecificationResponse>
    getProductSpecifications(UUID productId) {

        Product product = findProduct(productId);

        return mapper.toSpecificationList(

                productSpecificationRepository
                        .findByProduct(product)

        );

    }

    private UUID getAuthenticatedProducerId() {

        var authentication =
                org.springframework.security.core.context.SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null
                || !authentication.isAuthenticated()
                || !(authentication.getPrincipal() instanceof UUID)) {

            throw new org.springframework.security.access.AccessDeniedException(
                    "Authenticated producer identity not found"
            );
        }

        return (UUID) authentication.getPrincipal();
    }

    private Product findProductForProducer(UUID productId) {

        UUID producerId = getAuthenticatedProducerId();

        Product product = findProduct(productId);

        if (!product.getProducerId().equals(producerId)) {
            throw new AccessDeniedException(
                    "You are not authorized to manage this product."
            );
        }

        return product;
    }

}




