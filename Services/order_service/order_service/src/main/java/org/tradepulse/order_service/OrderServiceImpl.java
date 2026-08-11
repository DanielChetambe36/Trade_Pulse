package org.tradepulse.order_service;

@Service
@RequiredArgsConstructor
public class OrderServiceImpl
        implements OrderService {

    private final CheckoutOrchestrator checkoutOrchestrator;

    @Override
    public OrderResponse createOrder(
            CreateOrderRequest request
    ) {

        CheckoutContext context =
                CheckoutContext.builder()
                        .request(request)
                        .build();

        return checkoutOrchestrator.checkout(
                context
        );

    }

}
