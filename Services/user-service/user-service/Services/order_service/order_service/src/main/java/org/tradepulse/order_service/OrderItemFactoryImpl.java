package org.tradepulse.order_service;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class OrderItemFactoryImpl
        implements OrderItemFactory {

    @Override
    public List<OrderItem> createItems(
            Order order,
            CreateOrderRequest request,
            List<ProductSnapshotDto> products
    ) {

        return request.getItems()
                .stream()
                .map(item -> buildItem(
                        order,
                        item,
                        products
                ))
                .collect(Collectors.toList());

    }

    private OrderItem buildItem(
            Order order,
            CreateOrderItemRequest requestItem,
            List<ProductSnapshotDto> products
    ) {

        ProductSnapshotDto product =
                products.stream()
                        .filter(p -> p.getId().equals(
                                requestItem.getProductId()
                        ))
                        .findFirst()
                        .orElseThrow();

        return OrderItem.builder()
                .order(order)
                .productId(product.getId())
                .shopId(product.getShopId())
                .sku(product.getSku())
                .productName(product.getName())
                .imageUrl(product.getImageUrl())
                .quantity(requestItem.getQuantity())
                .unitPrice(product.getPrice())
                .totalPrice(
                        product.getPrice()
                                .multiply(
                                        java.math.BigDecimal.valueOf(
                                                requestItem.getQuantity()
                                        )
                                )
                )
                .build();

    }

}
