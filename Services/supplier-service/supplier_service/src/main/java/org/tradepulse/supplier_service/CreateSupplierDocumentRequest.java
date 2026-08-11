package org.tradepulse.supplier_service;

import jakarta.validation.constraints.*;
import lombok.*;
import org.tradepulse.supplier_service.SupplierDocument;

import java.time.Instant;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateSupplierDocumentRequest {

    @NotNull(message = "Document type is required")
    private SupplierDocument.DocumentType documentType;

    @NotBlank(message = "Document name is required")
    @Size(max = 255)
    private String documentName;

    @NotBlank(message = "Document URL is required")
    @Size(max = 1000)
    private String documentUrl;

    @Size(max = 150)
    private String documentNumber;

    private Instant issuedAt;

    private Instant expiresAt;
}
