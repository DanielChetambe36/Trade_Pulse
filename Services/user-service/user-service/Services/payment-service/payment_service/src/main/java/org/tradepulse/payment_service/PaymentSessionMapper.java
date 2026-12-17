package org.tradepulse.payment_service;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import org.tradepulse.payment_service.PaymentSessionResponse;
import org.tradepulse.payment_service.PaymentSession;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface PaymentSessionMapper {

    PaymentSessionResponse toResponse(PaymentSession paymentSession);

    List<PaymentSessionResponse> toResponseList(List<PaymentSession> paymentSessions);
}
