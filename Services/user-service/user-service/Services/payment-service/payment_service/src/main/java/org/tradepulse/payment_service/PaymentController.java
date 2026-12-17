package org.tradepulse.payment_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.payment_service.CreatePaymentSessionRequest;
import org.tradepulse.payment_service.ProcessPaymentRequest;
import org.tradepulse.payment_service.RefundRequest;
import org.tradepulse.payment_service.SelectPaymentMethodRequest;
import org.tradepulse.payment_service.PaymentResponse;
import org.tradepulse.payment_service.PaymentSessionResponse;
import org.tradepulse.payment_service.PaymentVerificationResponse;
import org.tradepulse.payment_service.RefundResponse;
import org.tradepulse.payment_service.PaymentService;

import java.util.UUID;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    /*
     * ==========================================================
     * Payment Session
     * ==========================================================
     */

    @PostMapping("/session")
    public ResponseEntity<PaymentSessionResponse> createPaymentSession(
            @Valid @RequestBody CreatePaymentSessionRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(paymentService.createPaymentSession(request));
    }

    @GetMapping("/session/{paymentSessionId}")
    public ResponseEntity<PaymentSessionResponse> getPaymentSession(
            @PathVariable UUID paymentSessionId) {

        return ResponseEntity.ok(
                paymentService.getPaymentSession(paymentSessionId));
    }

    /*
     * ==========================================================
     * Payment Methods
     * ==========================================================
     */

    @GetMapping("/providers")
    public ResponseEntity<?> getPaymentMethods() {

        return ResponseEntity.ok(
                paymentService.getPaymentMethods());
    }

    @PostMapping("/select-method")
    public ResponseEntity<PaymentSessionResponse> selectPaymentMethod(
            @Valid @RequestBody SelectPaymentMethodRequest request) {

        return ResponseEntity.ok(
                paymentService.selectPaymentMethod(request));
    }

    /*
     * ==========================================================
     * Payment Processing
     * ==========================================================
     */

    @PostMapping("/process")
    public ResponseEntity<PaymentResponse> processPayment(
            @Valid @RequestBody ProcessPaymentRequest request) {

        return ResponseEntity.ok(
                paymentService.processPayment(request));
    }

    @GetMapping("/{paymentId}/verify")
    public ResponseEntity<PaymentVerificationResponse> verifyPayment(
            @PathVariable UUID paymentId) {

        return ResponseEntity.ok(
                paymentService.verifyPayment(paymentId));
    }

    @PostMapping("/{paymentId}/cancel")
    public ResponseEntity<PaymentResponse> cancelPayment(
            @PathVariable UUID paymentId) {

        return ResponseEntity.ok(
                paymentService.cancelPayment(paymentId));
    }

    @PostMapping("/{paymentId}/retry")
    public ResponseEntity<PaymentResponse> retryPayment(
            @PathVariable UUID paymentId) {

        return ResponseEntity.ok(
                paymentService.retryPayment(paymentId));
    }

    /*
     * ==========================================================
     * Refunds
     * ==========================================================
     */

    @PostMapping("/refund")
    public ResponseEntity<RefundResponse> requestRefund(
            @Valid @RequestBody RefundRequest request) {

        return ResponseEntity.ok(
                paymentService.requestRefund(request));
    }

}
