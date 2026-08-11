package org.tradepulse.supplier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.supplier_service.CreateSupplierDocumentRequest;
import org.tradepulse.supplier_service.SupplierDocumentResponse;
import org.tradepulse.supplier_service.UpdateSupplierDocumentVerificationRequest;
import org.tradepulse.supplier_service.SupplierDocument;
import org.tradepulse.supplier_service.SupplierNotFoundException;
import org.tradepulse.supplier_service.SupplierDocumentMapper;
import org.tradepulse.supplier_service.SupplierDocumentRepository;
import org.tradepulse.supplier_service.SupplierRepository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SupplierDocumentService {

    private final SupplierDocumentRepository documentRepository;
    private final SupplierRepository supplierRepository;
    private final SupplierDocumentMapper documentMapper;


    /*
     * ==========================================================
     * CREATE
     * ==========================================================
     */

    @Transactional
    public SupplierDocumentResponse createDocument(
            UUID supplierId,
            CreateSupplierDocumentRequest request
    ) {

        ensureSupplierExists(supplierId);

        SupplierDocument document =
                documentMapper.toEntity(request);

        document.setSupplierId(supplierId);

        document.setVerificationStatus(
                SupplierDocument.VerificationStatus.PENDING
        );

        SupplierDocument saved =
                documentRepository.save(document);

        return documentMapper.toResponse(saved);
    }


    /*
     * ==========================================================
     * GET DOCUMENTS
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public List<SupplierDocumentResponse> getDocuments(
            UUID supplierId
    ) {

        ensureSupplierExists(supplierId);

        return documentRepository
                .findBySupplierId(supplierId)
                .stream()
                .map(documentMapper::toResponse)
                .toList();
    }


    /*
     * ==========================================================
     * VERIFY / REJECT DOCUMENT
     * ==========================================================
     */

    @Transactional
    public SupplierDocumentResponse
    updateVerification(
            UUID documentId,
            UUID adminUserId,
            UpdateSupplierDocumentVerificationRequest request
    ) {

        SupplierDocument document =
                documentRepository
                        .findById(documentId)
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Supplier document not found"
                                )
                        );

        document.setVerificationStatus(
                request.getVerificationStatus()
        );

        document.setRejectionReason(
                request.getRejectionReason()
        );

        if (
                request.getVerificationStatus()
                        == SupplierDocument.VerificationStatus.VERIFIED
        ) {

            document.setVerifiedBy(
                    adminUserId
            );

            document.setVerifiedAt(
                    Instant.now()
            );

            document.setRejectionReason(null);
        }

        SupplierDocument updated =
                documentRepository.save(document);

        return documentMapper.toResponse(updated);
    }


    /*
     * ==========================================================
     * DELETE
     * ==========================================================
     */

    @Transactional
    public void deleteDocument(
            UUID supplierId,
            UUID documentId
    ) {

        SupplierDocument document =
                documentRepository
                        .findById(documentId)
                        .filter(existing ->
                                existing
                                        .getSupplierId()
                                        .equals(supplierId)
                        )
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Supplier document not found"
                                )
                        );

        documentRepository.delete(document);
    }


    private void ensureSupplierExists(
            UUID supplierId
    ) {

        if (!supplierRepository.existsById(supplierId)) {

            throw new SupplierNotFoundException(
                    supplierId
            );
        }
    }
}
