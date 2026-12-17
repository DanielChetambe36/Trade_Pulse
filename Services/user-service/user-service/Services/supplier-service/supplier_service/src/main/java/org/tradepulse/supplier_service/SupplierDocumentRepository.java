package org.tradepulse.supplier_service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.tradepulse.supplier_service.SupplierDocument;

import java.util.List;
import java.util.UUID;

public interface SupplierDocumentRepository
        extends JpaRepository<SupplierDocument, UUID> {

    List<SupplierDocument> findBySupplierId(
            UUID supplierId
    );

    Page<SupplierDocument> findBySupplierId(
            UUID supplierId,
            Pageable pageable
    );

    List<SupplierDocument>
    findBySupplierIdAndVerificationStatus(
            UUID supplierId,
            SupplierDocument.VerificationStatus status
    );
}
