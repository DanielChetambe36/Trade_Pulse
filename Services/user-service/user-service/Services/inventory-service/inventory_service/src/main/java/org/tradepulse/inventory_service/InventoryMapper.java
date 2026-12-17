package org.tradepulse.inventory_service;

import org.mapstruct.*;
import org.tradepulse.inventory_service.InventoryRequest;
import org.tradepulse.inventory_service.InventoryResponse;
import org.tradepulse.inventory_service.InventorySummaryResponse;
import org.tradepulse.inventory_service.Inventory;

@Mapper(componentModel = "spring")
public interface InventoryMapper {

    /*
     * Entity -> Response
     */
    @Mapping(target = "availableQuantity",
            expression = "java(inventory.getAvailableQuantity())")
    @Mapping(target = "status",
            expression = "java(inventory.getStatus().name())")
    InventoryResponse toResponse(Inventory inventory);

    /*
     * Entity -> Summary
     */
    @Mapping(target = "availableQuantity",
            expression = "java(inventory.getAvailableQuantity())")
    @Mapping(target = "status",
            expression = "java(inventory.getStatus().name())")
    InventorySummaryResponse toSummary(Inventory inventory);

    /*
     * Request -> Entity
     */
    Inventory toEntity(InventoryRequest request);

    /*
     * Update existing entity
     */
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntity(
            InventoryRequest request,
            @MappingTarget Inventory inventory
    );
}
