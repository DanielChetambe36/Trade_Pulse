package org.tradepulse.payment_service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.payment_service.InvoiceResponse;
import org.tradepulse.payment_service.PaymentHistoryResponse;
import org.tradepulse.payment_service.ReceiptResponse;
import org.tradepulse.payment_service.PaymentService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentDiscoveryController {

    private final PaymentService paymentService;

    /*
     * ==========================================================
     * Receipts & Invoices
     * ==========================================================
     */

    @GetMapping("/receipt/{paymentId}")
    public ResponseEntity<ReceiptResponse> getReceipt(
            @PathVariable UUID paymentId) {

        return ResponseEntity.ok(
                paymentService.getReceipt(paymentId));
    }

    @GetMapping("/invoice/{paymentId}")
    public ResponseEntity<InvoiceResponse> getInvoice(
            @PathVariable UUID paymentId) {

        return ResponseEntity.ok(
                paymentService.getInvoice(paymentId));
    }

    /*
     * ==========================================================
     * Payment History
     * ==========================================================
     */

    @GetMapping("/history")
    public ResponseEntity<List<PaymentHistoryResponse>> getPaymentHistory() {

        return ResponseEntity.ok(
                paymentService.getPaymentHistory());
    }

}
