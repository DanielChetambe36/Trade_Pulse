package org.tradepulse.payment_service;

import org.tradepulse.payment_service.CreatePaymentSessionRequest;
import org.tradepulse.payment_service.ProcessPaymentRequest;
import org.tradepulse.payment_service.RefundRequest;
import org.tradepulse.payment_service.SelectPaymentMethodRequest;

import java.util.List;
import java.util.UUID;

public interface PaymentService {

    /*
     * ==========================================================
     * Payment Session
     * ==========================================================
     */

    PaymentSessionResponse createPaymentSession(
            CreatePaymentSessionRequest request);

    PaymentSessionResponse getPaymentSession(
            UUID paymentSessionId);

    /*
     * ==========================================================
     * Payment Methods
     * ==========================================================
     */

    List<PaymentMethodResponse> getPaymentMethods();

    PaymentSessionResponse selectPaymentMethod(
            SelectPaymentMethodRequest request);

    /*
     * ==========================================================
     * Payment Processing
     * ==========================================================
     */

    PaymentResponse processPayment(
            ProcessPaymentRequest request);

    PaymentVerificationResponse verifyPayment(
            UUID paymentId);

    PaymentResponse cancelPayment(
            UUID paymentId);

    PaymentResponse retryPayment(
            UUID paymentId);

    /*
     * ==========================================================
     * Receipts & Invoices
     * ==========================================================
     */

    ReceiptResponse getReceipt(
            UUID paymentId);

    InvoiceResponse getInvoice(
            UUID paymentId);

    /*
     * ==========================================================
     * Payment History
     * ==========================================================
     */

    List<PaymentHistoryResponse> getPaymentHistory();

    /*
     * ==========================================================
     * Refunds
     * ==========================================================
     */

    RefundResponse requestRefund(
            RefundRequest request);

}
