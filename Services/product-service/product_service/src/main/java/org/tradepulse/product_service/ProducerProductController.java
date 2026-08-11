package org.tradepulse.product_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.tradepulse.product_service.CreateProductRequest;
import org.tradepulse.product_service.UpdateProductRequest;
import org.tradepulse.product_service.ProductImageResponse;
import org.tradepulse.product_service.ProductResponse;
import org.tradepulse.product_service.ProductSummaryResponse;
import org.tradepulse.product_service.ProductService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/producer/products")
@RequiredArgsConstructor
public class ProducerProductController {

    private final ProductService productService;

    /* ==========================================================
       CREATE PRODUCT
    ========================================================== */

    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(
            @Valid @RequestBody CreateProductRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(productService.createProduct(request));
    }

    /* ==========================================================
       UPDATE PRODUCT
    ========================================================== */

    @PutMapping("/{productId}")
    public ResponseEntity<ProductResponse> updateProduct(
            @PathVariable UUID productId,
            @Valid @RequestBody UpdateProductRequest request) {

        return ResponseEntity.ok(
                productService.updateProduct(productId, request)
        );
    }

    /* ==========================================================
       DELETE PRODUCT
    ========================================================== */

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable UUID productId) {

        productService.deleteProduct(productId);

        return ResponseEntity.noContent().build();
    }

    /* ==========================================================
       PUBLISH
    ========================================================== */

    @PatchMapping("/{productId}/publish")
    public ResponseEntity<ProductResponse> publishProduct(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productService.publishProduct(productId)
        );
    }

    /* ==========================================================
       ARCHIVE
    ========================================================== */

    @PatchMapping("/{productId}/archive")
    public ResponseEntity<ProductResponse> archiveProduct(
            @PathVariable UUID productId) {

        return ResponseEntity.ok(
                productService.archiveProduct(productId)
        );
    }

    /* ==========================================================
       UPLOAD IMAGES
    ========================================================== */

    @PostMapping(
            value = "/{productId}/images",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ResponseEntity<List<ProductImageResponse>> uploadImages(
            @PathVariable UUID productId,
            @RequestPart("files") MultipartFile[] files) {

        return ResponseEntity.ok(
                productService.uploadImages(productId, files)
        );
    }

    /* ==========================================================
       DELETE IMAGE
    ========================================================== */

    @DeleteMapping("/{productId}/images/{imageId}")
    public ResponseEntity<Void> deleteImage(
            @PathVariable UUID productId,
            @PathVariable UUID imageId) {

        productService.deleteImage(productId, imageId);

        return ResponseEntity.noContent().build();
    }

    /* ==========================================================
       MY PRODUCTS
    ========================================================== */

    @GetMapping("/my-products")
    public ResponseEntity<Page<ProductSummaryResponse>> getMyProducts(
            Pageable pageable) {

        return ResponseEntity.ok(
                productService.getMyProducts(pageable)
        );
    }

    @GetMapping
    public ResponseEntity<Page<ProductSummaryResponse>> getProducts(
            @ModelAttribute ProductFilterRequest filter,
            Pageable pageable) {

        return ResponseEntity.ok(
                productService.getProducts(filter, pageable)
        );
    }

}
