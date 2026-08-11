package org.tradepulse.supplier_service;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.tradepulse.supplier_service.SupplyOrderResponse;
import org.tradepulse.supplier_service.SupplyOrder;

@Mapper(componentModel = "spring")
public interface SupplyOrderMapper {

    SupplyOrderResponse toResponse(
            SupplyOrder order
    );

    @Mapping(
            target = "id",
            ignore = true
    )
    @Mapping(
            target = "orderNumber",
            ignore = true
    )
    @Mapping(
            target = "supplierId",
            ignore = true
    )
    @Mapping(
            target = "productId",
            ignore = true
    )
    @Mapping(
            target = "fulfilledQuantity",
            ignore = true
    )
    @Mapping(
            target = "subtotal",
            ignore = true
    )
    @Mapping(
            target = "shippingCost",
            ignore = true
    )
    @Mapping(
            target = "totalAmount",
            ignore = true
    )
    @Mapping(
            target = "status",
            ignore = true
    )
    @Mapping(
            target = "expectedDeliveryDate",
            ignore = true
    )
    @Mapping(
            target = "shippedAt",
            ignore = true
    )
    @Mapping(
            target = "deliveredAt",
            ignore = true
    )
    @Mapping(
            target = "completedAt",
            ignore = true
    )
    @Mapping(
            target = "cancelledAt",
            ignore = true
    )
    @Mapping(
            target = "createdAt",
            ignore = true
    )
    @Mapping(
            target = "updatedAt",
            ignore = true
    )
    SupplyOrder toEntity(
            CreateSupplyOrderMapperSource source
    );

    /*
     * Internal mapper source.
     */
    record CreateSupplyOrderMapperSource(
            java.util.UUID shopId,
            java.util.UUID supplyOfferId,
            Integer quantity
    ) {}
}
