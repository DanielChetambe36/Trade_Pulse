package org.tradepulse.inventory_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.inventory_service.Inventory;
import org.tradepulse.inventory_service.StockMovement;
import org.tradepulse.inventory_service.MovementType;
import org.tradepulse.inventory_service.InventoryNotFoundException;
import org.tradepulse.inventory_service.InventoryMapper;
import org.tradepulse.inventory_service.InventoryRepository;
import org.tradepulse.inventory_service.StockMovementRepository;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;
    private final StockMovementRepository stockMovementRepository;
    private final InventoryMapper inventoryMapper;

    /*
     * ============================================================
     * Helper Methods
     * ============================================================
     */

    private Inventory getInventory(UUID inventoryId) {

        return inventoryRepository.findById(inventoryId)
                .orElseThrow(() ->
                        new InventoryNotFoundException(
                                "Inventory not found: " + inventoryId));
    }

    private void createMovement(
            UUID inventoryId,
            MovementType type,
            Integer quantity,
            String reason
    ) {

        StockMovement movement = StockMovement.builder()
                .inventoryId(inventoryId)
                .movementType(type)
                .quantity(quantity)
                .reason(reason)
                .build();

        stockMovementRepository.save(movement);
    }

    /*
     * ============================================================
     * CRUD
     * ============================================================
     */

    @Override
    public List<InventoryResponse> getAllInventories() {

        return inventoryRepository.findAll()

                .stream()

                .map(inventoryMapper::toResponse)

                .toList();
    }

    @Override
    public InventoryResponse getInventoryById(UUID inventoryId) {

        return inventoryMapper.toResponse(
                getInventory(inventoryId));
    }

    @Override
    public List<InventorySummaryResponse> getInventoryByProduct(
            UUID productId) {

        return inventoryRepository.findByProductId(productId)

                .stream()

                .map(inventoryMapper::toSummary)

                .toList();
    }

    @Override
    public List<InventorySummaryResponse> getInventoryByShop(
            UUID shopId) {

        return inventoryRepository.findByShopId(shopId)

                .stream()

                .map(inventoryMapper::toSummary)

                .toList();
    }

    @Override
    @Transactional
    public InventoryResponse createInventory(
            InventoryRequest request) {

        if (inventoryRepository.existsByShopIdAndProductId(
                request.getShopId(),
                request.getProductId())) {

            throw new IllegalArgumentException(
                    "Inventory already exists for this product.");
        }

        Inventory inventory = inventoryMapper.toEntity(request);

        inventory.updateStatus();

        Inventory saved =
                inventoryRepository.save(inventory);

        createMovement(
                saved.getId(),
                MovementType.PURCHASE,
                saved.getQuantity(),
                "Initial Stock");

        return inventoryMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public InventoryResponse updateInventory(
            UUID inventoryId,
            InventoryRequest request) {

        Inventory inventory = getInventory(inventoryId);

        inventoryMapper.updateEntity(request, inventory);

        inventory.updateStatus();

        Inventory saved =
                inventoryRepository.save(inventory);

        return inventoryMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public void deleteInventory(UUID inventoryId) {

        Inventory inventory = getInventory(inventoryId);

        inventoryRepository.delete(inventory);
    }

    @Override
    @Transactional
    public InventoryResponse increaseStock(
            UUID inventoryId,
            StockIncreaseRequest request) {

        Inventory inventory = getInventory(inventoryId);

        inventory.increaseStock(request.getQuantity());

        Inventory saved = inventoryRepository.save(inventory);

        createMovement(
                saved.getId(),
                MovementType.PURCHASE,
                request.getQuantity(),
                "Stock increased"
        );

        return inventoryMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public InventoryResponse decreaseStock(
            UUID inventoryId,
            StockDecreaseRequest request) {

        Inventory inventory = getInventory(inventoryId);

        inventory.decreaseStock(request.getQuantity());

        Inventory saved = inventoryRepository.save(inventory);

        createMovement(
                saved.getId(),
                MovementType.SALE,
                request.getQuantity(),
                "Stock decreased"
        );

        return inventoryMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public InventoryResponse reserveStock(
            UUID inventoryId,
            StockReservationRequest request) {

        Inventory inventory = getInventory(inventoryId);

        inventory.reserveStock(request.getQuantity());

        Inventory saved = inventoryRepository.save(inventory);

        createMovement(
                saved.getId(),
                MovementType.RESERVATION,
                request.getQuantity(),
                "Stock reserved"
        );

        return inventoryMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public InventoryResponse releaseReservedStock(
            UUID inventoryId,
            StockReleaseRequest request) {

        Inventory inventory = getInventory(inventoryId);

        inventory.releaseReservation(request.getQuantity());

        Inventory saved = inventoryRepository.save(inventory);

        createMovement(
                saved.getId(),
                MovementType.RELEASE,
                request.getQuantity(),
                "Reservation released"
        );

        return inventoryMapper.toResponse(saved);
    }

    @Override
    @Transactional
    public InventoryResponse adjustStock(
            UUID inventoryId,
            StockAdjustmentRequest request) {

        Inventory inventory = getInventory(inventoryId);

        inventory.adjustStock(request.getQuantity());

        Inventory saved = inventoryRepository.save(inventory);

        createMovement(
                saved.getId(),
                MovementType.ADJUSTMENT,
                request.getQuantity(),
                request.getReason()
        );

        return inventoryMapper.toResponse(saved);
    }

    @Override
    public List<InventorySummaryResponse> getLowStockInventories() {

        return inventoryRepository.findLowStockInventories()

                .stream()

                .map(inventoryMapper::toSummary)

                .toList();
    }

}
