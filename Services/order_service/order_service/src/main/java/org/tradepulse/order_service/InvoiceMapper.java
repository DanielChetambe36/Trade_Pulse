package org.tradepulse.order_service;

import org.mapstruct.Mapper;
import org.tradepulse.order_service.InvoiceResponse;
import org.tradepulse.order_service.Invoice;
import org.tradepulse.order_service.MapperConfiguration;

@Mapper(config = MapperConfiguration.class)
public interface InvoiceMapper {

    InvoiceResponse toResponse(
            Invoice invoice
    );

}
