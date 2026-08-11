package org.tradepulse.payment_service;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.ReportingPolicy;
import org.tradepulse.payment_service.RefundResponse;
import org.tradepulse.payment_service.Refund;

import java.util.List;

@Mapper(
        componentModel = "spring",
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface RefundMapper {

    @Mapping(target = "refundId", source = "id")
    RefundResponse toResponse(Refund refund);

    List<RefundResponse> toResponseList(List<Refund> refunds);
}
