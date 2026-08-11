package org.tradepulse.order_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CheckoutOrchestratorImpl implements CheckoutOrchestrator {

    private final ValidationService validationService;
    private final ProductIntegrationService productIntegrationService;
    private final InventoryIntegrationService inventoryIntegrationService;
    private final PricingService pricingService;
    private final OrderNumberService orderNumberService;
    private final OrderRepository orderRepository;
    private final OrderMapper orderMapper;
    private final PaymentIntegrationService paymentIntegrationService;
    private final InvoiceGenerationService invoiceGenerationService;
    private final InvoiceRepository invoiceRepository;
    private final EventService eventService;
    private final NotificationIntegrationService notificationService;

    @Override
    @Transactional
    public OrderResponse checkout(
            CheckoutContext context
    ) {

        try {

            // 1. Validate request

            // 2. Load product snapshots

            // 3. Validate products

            // 4. Reserve inventory

            // 5. Calculate pricing

            // 6. Build Order

            // 7. Persist Order

            // 8. Initiate payment

            // 9. Generate Invoice

            // 10. Save Invoice

            // 11. Publish Event

            // 12. Notify Customer

            return orderMapper.toResponse(
                    context.getOrder()
            );

        } catch (Exception ex) {

            compensate(context);

            throw ex;

        }

    }

    private void compensate(
            CheckoutContext context
    ) {

        if (context.getReservation() != null) {
            inventoryIntegrationService.releaseInventory(
                    context.getReservation().getReservationId()
            );
        }

        if (context.getPaymentId() != null) {
            paymentIntegrationService.cancelPayment(
                    context.getPaymentId()
            );
        }

    }

}