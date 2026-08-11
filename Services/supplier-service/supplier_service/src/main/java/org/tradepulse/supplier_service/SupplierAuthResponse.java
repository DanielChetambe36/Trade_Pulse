package org.tradepulse.supplier_service;

import lombok.*;
import org.tradepulse.supplier_service.SupplierResponse;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SupplierAuthResponse {

    private String token;

    private String refreshToken;

    private SupplierResponse supplier;
}
