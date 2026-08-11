package org.tradepulse.payment_service;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.tradepulse.payment_service.PaymentHistoryResponse;
import org.tradepulse.payment_service.PaymentResponse;
import org.tradepulse.payment_service.Payment;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface PaymentMapper {

    PaymentResponse toResponse(Payment payment);

    List<PaymentResponse> toResponseList(List<Payment> payments);

    @Mapping(target = "paymentId", source = "id")
    PaymentHistoryResponse toHistoryResponse(Payment payment);

    List<PaymentHistoryResponse> toHistoryResponseList(List<Payment> payments);
}
