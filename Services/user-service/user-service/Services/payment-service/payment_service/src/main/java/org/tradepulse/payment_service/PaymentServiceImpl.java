package org.tradepulse.payment_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.payment_service.CheckoutClient;
import org.tradepulse.payment_service.OrderClient;
import org.tradepulse.payment_service.UserClient;
import org.tradepulse.payment_service.PaymentMapper;
import org.tradepulse.payment_service.PaymentSessionMapper;
import org.tradepulse.payment_service.RefundMapper;
import org.tradepulse.payment_service.CreatePaymentSessionRequest;
import org.tradepulse.payment_service.ProcessPaymentRequest;
import org.tradepulse.payment_service.RefundRequest;
import org.tradepulse.payment_service.SelectPaymentMethodRequest;
import org.tradepulse.payment_service.PaymentRepository;
import org.tradepulse.payment_service.PaymentSessionRepository;
import org.tradepulse.payment_service.RefundRepository;
import org.tradepulse.payment_service.PaymentService;
import org.tradepulse.payment_service.PaymentSession;
import org.tradepulse.payment_service.PaymentStatus;
import org.tradepulse.payment_service.PaymentSession;
import org.tradepulse.payment_service.PaymentSessionNotFoundException;
import org.tradepulse.payment_service.PaymentMethod;
import java.time.LocalDateTime;

import org.tradepulse.payment_service.PaymentSession;
import org.tradepulse.payment_service.PaymentStatus;
import org.tradepulse.payment_service.InvalidPaymentException;
import org.tradepulse.payment_service.PaymentSessionNotFoundException;
import java.time.LocalDateTime;

import org.tradepulse.payment_service.Payment;
import org.tradepulse.payment_service.PaymentProvider;
import org.tradepulse.payment_service.PaymentSession;
import org.tradepulse.payment_service.PaymentStatus;
import org.tradepulse.payment_service.InvalidPaymentException;
import org.tradepulse.payment_service.PaymentSessionNotFoundException;
import jakarta.transaction.Transactional;
import java.time.LocalDateTime;

import org.tradepulse.payment_service.PaymentCompletedEvent;
import org.tradepulse.payment_service.PaymentEventPublisher;
import org.tradepulse.payment_service.PaymentFailedEvent;
import org.tradepulse.payment_service.PaymentGateway;
import org.tradepulse.payment_service.PaymentGatewayFactory;
import org.tradepulse.payment_service.PaymentGatewayResult;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentSessionRepository paymentSessionRepository;
    private final RefundRepository refundRepository;

    private final PaymentMapper paymentMapper;
    private final PaymentSessionMapper paymentSessionMapper;
    private final RefundMapper refundMapper;

    private final CheckoutClient checkoutClient;
    private final OrderClient orderClient;
    private final UserClient userClient;
    private final PaymentGatewayFactory paymentGatewayFactory;
    private final PaymentEventPublisher paymentEventPublisher;
    private final PaymentEventPublisher paymentEventPublisher;

    /*
     * ==========================================================
     * Payment Session
     * ==========================================================
     */

    @Override
    public PaymentSessionResponse createPaymentSession(
            CreatePaymentSessionRequest request) {

        paymentSessionRepository.findByCheckoutSessionId(
                        request.checkoutSessionId())
                .ifPresent(session -> {
                    throw new IllegalStateException(
                            "Payment session already exists for checkout session: "
                                    + request.checkoutSessionId());
                });

        var checkout = checkoutClient.getCheckoutSession(
                request.checkoutSessionId());

        PaymentSession paymentSession = PaymentSession.builder()
                .checkoutSessionId(checkout.checkoutSessionId())
                .orderId(checkout.orderId())
                .customerId(checkout.customerId())
                .amount(checkout.totalAmount())
                .currency(checkout.currency())
                .status(PaymentStatus.PENDING)
                .build();

        paymentSession = paymentSessionRepository.save(paymentSession);

        return paymentSessionMapper.toResponse(paymentSession);
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentSessionResponse getPaymentSession(
            UUID paymentSessionId) {

        PaymentSession paymentSession = paymentSessionRepository
                .findById(paymentSessionId)
                .orElseThrow(() -> new PaymentSessionNotFoundException(
                        "Payment session not found: " + paymentSessionId));

        return paymentSessionMapper.toResponse(paymentSession);
    }

    /*
     * ==========================================================
     * Payment Methods
     * ==========================================================
     */

    @Override
    @Transactional(readOnly = true)
    public List<PaymentMethodResponse> getPaymentMethods() {

        return List.of(

                new PaymentMethodResponse(
                        PaymentMethod.MPESA,
                        "M-PESA",
                        true
                ),

                new PaymentMethodResponse(
                        PaymentMethod.CARD,
                        "Credit / Debit Card",
                        true
                ),

                new PaymentMethodResponse(
                        PaymentMethod.PAYPAL,
                        "PayPal",
                        true
                ),

                new PaymentMethodResponse(
                        PaymentMethod.BANK_TRANSFER,
                        "Bank Transfer",
                        true
                ),

                new PaymentMethodResponse(
                        PaymentMethod.GOOGLE_PAY,
                        "Google Pay",
                        false
                ),

                new PaymentMethodResponse(
                        PaymentMethod.APPLE_PAY,
                        "Apple Pay",
                        false
                ),

                new PaymentMethodResponse(
                        PaymentMethod.CASH_ON_DELIVERY,
                        "Cash On Delivery",
                        true
                )
        );
    }

    @Override
    public PaymentSessionResponse selectPaymentMethod(
            SelectPaymentMethodRequest request) {

        PaymentSession paymentSession = paymentSessionRepository
                .findById(request.paymentSessionId())
                .orElseThrow(() -> new PaymentSessionNotFoundException(
                        "Payment session not found: " + request.paymentSessionId()));

        if (paymentSession.getStatus() == PaymentStatus.PAID) {
            throw new InvalidPaymentException(
                    "Payment has already been completed.");
        }

        if (paymentSession.getStatus() == PaymentStatus.CANCELLED) {
            throw new InvalidPaymentException(
                    "Payment session has been cancelled.");
        }

        if (paymentSession.getStatus() == PaymentStatus.EXPIRED) {
            throw new InvalidPaymentException(
                    "Payment session has expired.");
        }

        if (paymentSession.getExpiresAt().isBefore(LocalDateTime.now())) {

            paymentSession.setStatus(PaymentStatus.EXPIRED);

            paymentSessionRepository.save(paymentSession);

            throw new InvalidPaymentException(
                    "Payment session has expired.");
        }

        paymentSession.setSelectedMethod(request.paymentMethod());

        paymentSession = paymentSessionRepository.save(paymentSession);

        return paymentSessionMapper.toResponse(paymentSession);
    }

    /*
     * ==========================================================
     * Payment Processing
     * ==========================================================
     */

    @Override
    @Transactional
    public PaymentResponse processPayment(
            ProcessPaymentRequest request) {

        PaymentSession session = paymentSessionRepository
                .findById(request.paymentSessionId())
                .orElseThrow(() ->
                        new PaymentSessionNotFoundException(
                                "Payment session not found."));

        if (session.getStatus() == PaymentStatus.PAID) {
            throw new InvalidPaymentException(
                    "Payment has already been completed.");
        }

        if (session.getSelectedMethod() == null) {
            throw new InvalidPaymentException(
                    "Select a payment method first.");
        }

        validatePaymentPayload(request);

        Payment payment = Payment.builder()
                .paymentReference(generatePaymentReference())
                .checkoutSessionId(session.getCheckoutSessionId())
                .orderId(session.getOrderId())
                .customerId(session.getCustomerId())
                .amount(session.getAmount())
                .currency(session.getCurrency())
                .paymentMethod(session.getSelectedMethod())
                .provider(determineProvider(session.getSelectedMethod()))
                .status(PaymentStatus.PROCESSING)
                .build();

        payment = paymentRepository.save(payment);

        /*
         * =====================================================
         * Process Payment Through Selected Gateway
         * =====================================================
         */
        PaymentGateway gateway =
                paymentGatewayFactory.getGateway(payment.getProvider());

        PaymentGatewayResult result =
                gateway.process(payment, request);

        if (!result.success()) {

            payment.setStatus(PaymentStatus.FAILED);
            payment.setFailureReason(result.failureReason());

            paymentRepository.save(payment);

            paymentEventPublisher.publishPaymentFailed(
                    new PaymentFailedEvent(
                            payment.getId(),
                            payment.getOrderId(),
                            payment.getCustomerId(),
                            result.failureReason()
                    )
            );

            throw new InvalidPaymentException(
                    result.failureReason());
        }

        payment.setStatus(PaymentStatus.PAID);
        payment.setTransactionReference(
                result.transactionReference());
        payment.setProviderReference(
                result.providerReference());
        payment.setAuthorizationCode(
                result.authorizationCode());
        payment.setPaidAt(LocalDateTime.now());

        payment = paymentRepository.save(payment);

        session.setStatus(PaymentStatus.PAID);
        paymentSessionRepository.save(session);

        // Keep this until the Order Service consumes PaymentCompletedEvent.
        // Remove it once event-driven communication is fully implemented.
        orderClient.markOrderAsPaid(session.getOrderId());

        paymentEventPublisher.publishPaymentCompleted(
                new PaymentCompletedEvent(
                        payment.getId(),
                        payment.getOrderId(),
                        payment.getCustomerId(),
                        payment.getAmount(),
                        payment.getCurrency(),
                        payment.getPaymentReference(),
                        payment.getTransactionReference(),
                        payment.getPaidAt()
                )
        );

        paymentEventPublisher.publishPaymentFailed(
                new PaymentFailedEvent(
                        payment.getId(),
                        payment.getOrderId(),
                        payment.getCustomerId(),
                        payment.getFailureReason()
                )
        );

        paymentEventPublisher.publishRefundProcessed(
                new RefundProcessedEvent(
                        refund.getId(),
                        refund.getPaymentId(),
                        refund.getCustomerId(),
                        refund.getAmount(),
                        refund.getProcessedAt()
                )
        );

        return paymentMapper.toResponse(payment);
    }

    @Override
    @Transactional(readOnly = true)
    public PaymentVerificationResponse verifyPayment(UUID paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new PaymentNotFoundException(
                                "Payment not found: " + paymentId));

        return new PaymentVerificationResponse(
                payment.getId(),
                payment.getPaymentReference(),
                payment.getStatus(),
                payment.getStatus() == PaymentStatus.PAID,
                payment.getPaidAt()
        );
    }

    @Override
    public PaymentResponse cancelPayment(UUID paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new PaymentNotFoundException(
                                "Payment not found: " + paymentId));

        if (payment.getStatus() == PaymentStatus.PAID) {
            throw new InvalidPaymentException(
                    "A completed payment cannot be cancelled.");
        }

        payment.setStatus(PaymentStatus.CANCELLED);

        payment = paymentRepository.save(payment);

        return paymentMapper.toResponse(payment);
    }

    @Override
    public PaymentResponse retryPayment(UUID paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new PaymentNotFoundException(
                                "Payment not found: " + paymentId));

        if (payment.getStatus() != PaymentStatus.FAILED) {
            throw new InvalidPaymentException(
                    "Only failed payments can be retried.");
        }

        payment.setStatus(PaymentStatus.PROCESSING);

        payment = paymentRepository.save(payment);

        /*
         * Retry payment provider here.
         */

        payment.setStatus(PaymentStatus.PAID);
        payment.setPaidAt(LocalDateTime.now());
        payment.setTransactionReference(UUID.randomUUID().toString());

        payment = paymentRepository.save(payment);

        return paymentMapper.toResponse(payment);
    }

    /*
     * ==========================================================
     * Receipts & Invoices
     * ==========================================================
     */

    @Override
    @Transactional(readOnly = true)
    public ReceiptResponse getReceipt(UUID paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new PaymentNotFoundException(
                                "Payment not found."));

        return new ReceiptResponse(
                "RCT-" + payment.getPaymentReference(),
                payment.getPaymentReference(),
                payment.getTransactionReference(),
                payment.getAmount(),
                payment.getCurrency(),
                payment.getPaidAt()
        );
    }

    @Override
    @Transactional(readOnly = true)
    public InvoiceResponse getInvoice(UUID paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() ->
                        new PaymentNotFoundException(
                                "Payment not found."));

        return new InvoiceResponse(
                "INV-" + payment.getPaymentReference(),
                payment.getPaymentReference(),
                payment.getAmount(),
                payment.getCurrency(),
                payment.getCreatedAt()
        );
    }

    /*
     * ==========================================================
     * Payment History
     * ==========================================================
     */

    @Override
    @Transactional(readOnly = true)
    public List<PaymentHistoryResponse> getPaymentHistory() {

        UUID customerId = userClient.getCurrentUser().id();

        return paymentMapper.toHistoryResponseList(
                paymentRepository.findByCustomerId(customerId)
        );
    }

    /*
     * ==========================================================
     * Refunds
     * ==========================================================
     */

    @Override
    public RefundResponse requestRefund(
            RefundRequest request) {

        Payment payment = paymentRepository.findById(
                        request.paymentId())
                .orElseThrow(() ->
                        new PaymentNotFoundException(
                                "Payment not found."));

        if (payment.getStatus() != PaymentStatus.PAID) {
            throw new InvalidPaymentException(
                    "Only completed payments can be refunded.");
        }

        Refund refund = Refund.builder()
                .paymentId(payment.getId())
                .customerId(payment.getCustomerId())
                .amount(payment.getAmount())
                .reason(request.reason())
                .status(RefundStatus.REQUESTED)
                .build();

        refund = refundRepository.save(refund);

        /*
         * Refund provider integration
         * Stripe / MPESA / PayPal
         */

        refund.setStatus(RefundStatus.COMPLETED);
        refund.setProcessedAt(LocalDateTime.now());

        refund = refundRepository.save(refund);

        payment.setStatus(PaymentStatus.REFUNDED);
        paymentRepository.save(payment);

        return refundMapper.toResponse(refund);
    }

    private PaymentProvider determineProvider(PaymentMethod method) {

        return switch (method) {

            case M_PESA -> PaymentProvider.MPESA;

            case PAYPAL -> PaymentProvider.PAYPAL;

            case CARD -> PaymentProvider.STRIPE;

            case BANK_TRANSFER -> PaymentProvider.MANUAL;

            case CASH_ON_DELIVERY -> PaymentProvider.MANUAL;

            case GOOGLE_PAY -> PaymentProvider.STRIPE;

            case APPLE_PAY -> PaymentProvider.STRIPE;
        };
    }

    private void validatePaymentPayload(ProcessPaymentRequest request) {

        switch (request.paymentMethod()) {

            case M_PESA -> {

                if (request.phoneNumber() == null ||
                        request.phoneNumber().isBlank()) {

                    throw new InvalidPaymentException(
                            "Phone number is required for M-PESA payments.");
                }
            }

            case CARD,
                 PAYPAL,
                 GOOGLE_PAY,
                 APPLE_PAY -> {

                if (request.providerToken() == null ||
                        request.providerToken().isBlank()) {

                    throw new InvalidPaymentException(
                            "Provider token is required.");
                }
            }

            default -> {
                // No additional validation required.
            }
        }
    }
}
