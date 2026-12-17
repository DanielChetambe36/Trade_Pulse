package org.tradepulse.inventory_service;

import jakarta.persistence.*;
import lombok.*;
import org.tradepulse.inventory_service.InventoryStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "inventory",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_shop_product",
                        columnNames = {"shop_id", "product_id"}
                )
        }
)
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "product_id", nullable = false)
    private UUID productId;

    @Column(name = "shop_id", nullable = false)
    private UUID shopId;

    @Column(nullable = false)
    @Builder.Default
    private Integer quantity = 0;

    @Column(name = "reserved_quantity", nullable = false)
    @Builder.Default
    private Integer reservedQuantity = 0;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal sellingPrice;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal costPrice;

    @Column(nullable = false)
    @Builder.Default
    private Integer reorderLevel = 10;

    @Column(length = 100)
    private String warehouseLocation;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private InventoryStatus status = InventoryStatus.ACTIVE;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @PrePersist
    void onCreate() {

        createdAt = LocalDateTime.now();

        updatedAt = createdAt;

        updateStatus();
    }

    @PreUpdate
    void onUpdate() {

        updatedAt = LocalDateTime.now();

        updateStatus();
    }

    @Transient
    public Integer getAvailableQuantity() {

        return quantity - reservedQuantity;
    }

    public boolean hasAvailableStock(int requestedQuantity) {

        return getAvailableQuantity() >= requestedQuantity;
    }

    public boolean isLowStock() {

        return quantity <= reorderLevel;
    }

    public void updateStatus() {

        if (status == InventoryStatus.ARCHIVED ||
                status == InventoryStatus.DISCONTINUED) {
            return;
        }

        if (quantity == 0) {

            status = InventoryStatus.OUT_OF_STOCK;

        } else if (quantity <= reorderLevel) {

            status = InventoryStatus.LOW_STOCK;

        } else {

            status = InventoryStatus.ACTIVE;
        }
    }

    public void increaseStock(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        this.quantity += quantity;

        updateStatus();
    }

    public void decreaseStock(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        if (this.quantity < quantity) {
            throw new IllegalArgumentException("Insufficient stock.");
        }

        this.quantity -= quantity;

        updateStatus();
    }

    public void reserveStock(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        if (getAvailableQuantity() < quantity) {
            throw new IllegalArgumentException("Insufficient available stock.");
        }

        this.reservedQuantity += quantity;
    }

    public void releaseReservation(int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException("Quantity must be greater than zero.");
        }

        if (reservedQuantity < quantity) {
            throw new IllegalArgumentException("Reserved quantity cannot become negative.");
        }

        this.reservedQuantity -= quantity;
    }

    public void adjustStock(int adjustment) {

        if ((this.quantity + adjustment) < 0) {
            throw new IllegalArgumentException("Adjustment would result in negative stock.");
        }

        this.quantity += adjustment;

        updateStatus();
    }
}
