package org.tradepulse.supplier_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.supplier_service.CreateSupplierDocumentRequest;
import org.tradepulse.supplier_service.SupplierDocumentResponse;
import org.tradepulse.supplier_service.UpdateSupplierDocumentVerificationRequest;
import org.tradepulse.supplier_service.SupplierDocumentService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/suppliers/{supplierId}/documents")
@RequiredArgsConstructor
public class SupplierDocumentController {

    private final SupplierDocumentService documentService;


    /*
     * ==========================================================
     * CREATE DOCUMENT
     * ==========================================================
     */

    @PostMapping
    public ResponseEntity<SupplierDocumentResponse>
    createDocument(

            @PathVariable UUID supplierId,

            @Valid
            @RequestBody
            CreateSupplierDocumentRequest request
    ) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(
                        documentService.createDocument(
                                supplierId,
                                request
                        )
                );
    }


    /*
     * ==========================================================
     * GET DOCUMENTS
     * ==========================================================
     */

    @GetMapping
    public ResponseEntity<List<SupplierDocumentResponse>>
    getDocuments(
            @PathVariable UUID supplierId
    ) {

        return ResponseEntity.ok(
                documentService.getDocuments(
                        supplierId
                )
        );
    }


    /*
     * ==========================================================
     * DELETE DOCUMENT
     * ==========================================================
     */

    @DeleteMapping("/{documentId}")
    public ResponseEntity<Void> deleteDocument(

            @PathVariable UUID supplierId,

            @PathVariable UUID documentId
    ) {

        documentService.deleteDocument(
                supplierId,
                documentId
        );

        return ResponseEntity
                .noContent()
                .build();
    }


    /*
     * ==========================================================
     * ADMIN VERIFICATION
     * ==========================================================
     */

    @PatchMapping(
            "/verification/{documentId}"
    )
    public ResponseEntity<SupplierDocumentResponse>
    updateVerification(

            @PathVariable UUID documentId,

            @Valid
            @RequestBody
            UpdateSupplierDocumentVerificationRequest request,

            Authentication authentication
    ) {

        UUID adminUserId =
                UUID.fromString(
                        authentication.getName()
                );

        return ResponseEntity.ok(
                documentService.updateVerification(
                        documentId,
                        adminUserId,
                        request
                )
        );
    }
}
