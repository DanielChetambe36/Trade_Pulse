package org.tradepulse.supplier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.supplier_service.ShopServiceClient;
import org.tradepulse.supplier_service.CreateSupplierShopRequest;
import org.tradepulse.supplier_service.SupplierShopResponse;
import org.tradepulse.supplier_service.SupplierShop;
import org.tradepulse.supplier_service.SupplierShopAlreadyExistsException;
import org.tradepulse.supplier_service.SupplierShopNotFoundException;
import org.tradepulse.supplier_service.SupplierNotFoundException;
import org.tradepulse.supplier_service.SupplierShopMapper;
import org.tradepulse.supplier_service.SupplierRepository;
import org.tradepulse.supplier_service.SupplierShopRepository;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SupplierShopService {

    private final SupplierShopRepository supplierShopRepository;

    private final SupplierRepository supplierRepository;

    private final SupplierShopMapper supplierShopMapper;

    private final ShopServiceClient shopServiceClient;


    /*
     * ==========================================================
     * REQUEST RELATIONSHIP
     * ==========================================================
     */

    private void validateShop(
            UUID shopId
    ) {

        try {

            ShopServiceClient.ShopResponse shop =
                    shopServiceClient.getShop(
                            shopId
                    );

            if (shop == null) {

                throw new ShopNotFoundException(
                        shopId
                );
            }

        } catch (ShopNotFoundException exception) {

            throw exception;

        } catch (Exception exception) {

            throw new ExternalServiceException(
                    "Unable to validate shop: "
                            + shopId,
                    exception
            );
        }
    }

    private Supplier validateSupplier(
            UUID supplierId
    ) {

        Supplier supplier =
                supplierRepository
                        .findById(supplierId)
                        .orElseThrow(
                                () -> new SupplierNotFoundException(
                                        supplierId
                                )
                        );

        if (
                supplier.getStatus()
                        != Supplier.SupplierStatus.ACTIVE
        ) {

            throw new IllegalStateException(
                    "Only active suppliers can establish shop relationships"
            );
        }

        return supplier;
    }

    @Transactional
    public SupplierShopResponse createRelationship(
            UUID supplierId,
            CreateSupplierShopRequest request
    ) {

        validateSupplier(
                supplierId
        );

        validateShop(
                request.getShopId()
        );

        if (
                supplierShopRepository
                        .existsBySupplierIdAndShopId(
                                supplierId,
                                request.getShopId()
                        )
        ) {

            throw new IllegalStateException(
                    "Supplier-shop relationship already exists"
            );
        }

        SupplierShop relationship =
                supplierShopMapper.toEntity(
                        request
                );

        relationship.setSupplierId(
                supplierId
        );

        relationship.setStatus(
                SupplierShop.SupplierShopStatus.PENDING
        );

        relationship.setPreferredSupplier(
                false
        );

        SupplierShop saved =
                supplierShopRepository.save(
                        relationship
                );

        return supplierShopMapper.toResponse(
                saved
        );
    }

    @Transactional
    public SupplierShopResponse requestRelationship(
            UUID supplierId,
            CreateSupplierShopRequest request
    ) {

        ensureSupplierExists(supplierId);

        ensureShopExists(
                request.getShopId()
        );

        ensureRelationshipDoesNotExist(
                supplierId,
                request.getShopId()
        );

        SupplierShop relationship =
                supplierShopMapper.toEntity(request);

        relationship.setSupplierId(
                supplierId
        );

        relationship.setStatus(
                SupplierShop.SupplierShopStatus.PENDING
        );

        relationship.setPreferredSupplier(false);

        relationship.setRequestedAt(
                Instant.now()
        );

        SupplierShop saved =
                supplierShopRepository.save(
                        relationship
                );

        return supplierShopMapper.toResponse(
                saved
        );
    }

    /*
     * ==========================================================
     * GET RELATIONSHIP
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public SupplierShopResponse getRelationship(
            UUID relationshipId
    ) {

        return supplierShopMapper.toResponse(
                getEntity(relationshipId)
        );
    }


    /*
     * ==========================================================
     * SUPPLIER RELATIONSHIPS
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplierShopResponse>
    getSupplierRelationships(
            UUID supplierId,
            Pageable pageable
    ) {

        ensureSupplierExists(supplierId);

        return supplierShopRepository
                .findBySupplierId(
                        supplierId,
                        pageable
                )
                .map(
                        supplierShopMapper::toResponse
                );
    }


    /*
     * ==========================================================
     * SHOP RELATIONSHIPS
     * ==========================================================
     */

    @Transactional(readOnly = true)
    public Page<SupplierShopResponse>
    getShopSuppliers(
            UUID shopId,
            Pageable pageable
    ) {

        ensureShopExists(shopId);

        return supplierShopRepository
                .findByShopId(
                        shopId,
                        pageable
                )
                .map(
                        supplierShopMapper::toResponse
                );
    }


    /*
     * ==========================================================
     * APPROVE
     * ==========================================================
     */

    @Transactional
    public SupplierShopResponse approveRelationship(
            UUID relationshipId
    ) {

        SupplierShop relationship =
                getEntity(relationshipId);

        relationship.setStatus(
                SupplierShop.SupplierShopStatus.ACTIVE
        );

        relationship.setApprovedAt(
                Instant.now()
        );

        relationship.setRejectedAt(
                null
        );

        return supplierShopMapper.toResponse(
                supplierShopRepository.save(
                        relationship
                )
        );
    }


    /*
     * ==========================================================
     * REJECT
     * ==========================================================
     */

    @Transactional
    public SupplierShopResponse rejectRelationship(
            UUID relationshipId
    ) {

        SupplierShop relationship =
                getEntity(relationshipId);

        relationship.setStatus(
                SupplierShop.SupplierShopStatus.REJECTED
        );

        relationship.setRejectedAt(
                Instant.now()
        );

        return supplierShopMapper.toResponse(
                supplierShopRepository.save(
                        relationship
                )
        );
    }


    /*
     * ==========================================================
     * SUSPEND
     * ==========================================================
     */

    @Transactional
    public SupplierShopResponse suspendRelationship(
            UUID relationshipId
    ) {

        SupplierShop relationship =
                getEntity(relationshipId);

        relationship.setStatus(
                SupplierShop.SupplierShopStatus.SUSPENDED
        );

        return supplierShopMapper.toResponse(
                supplierShopRepository.save(
                        relationship
                )
        );
    }


    /*
     * ==========================================================
     * TERMINATE
     * ==========================================================
     */

    @Transactional
    public SupplierShopResponse terminateRelationship(
            UUID relationshipId
    ) {

        SupplierShop relationship =
                getEntity(relationshipId);

        relationship.setStatus(
                SupplierShop.SupplierShopStatus.TERMINATED
        );

        return supplierShopMapper.toResponse(
                supplierShopRepository.save(
                        relationship
                )
        );
    }


    /*
     * ==========================================================
     * PREFERRED SUPPLIER
     * ==========================================================
     */

    @Transactional
    public SupplierShopResponse
    setPreferredSupplier(
            UUID relationshipId,
            boolean preferred
    ) {

        SupplierShop relationship =
                getEntity(relationshipId);

        relationship.setPreferredSupplier(
                preferred
        );

        return supplierShopMapper.toResponse(
                supplierShopRepository.save(
                        relationship
                )
        );
    }


    /*
     * ==========================================================
     * INTERNAL METHODS
     * ==========================================================
     */

    private SupplierShop getEntity(
            UUID relationshipId
    ) {

        return supplierShopRepository
                .findById(relationshipId)
                .orElseThrow(
                        () -> new SupplierShopNotFoundException(
                                relationshipId
                        )
                );
    }


    private void ensureSupplierExists(
            UUID supplierId
    ) {

        if (!supplierRepository.existsById(
                supplierId
        )) {

            throw new SupplierNotFoundException(
                    supplierId
            );
        }
    }


    private void ensureShopExists(
            UUID shopId
    ) {

        if (!shopServiceClient.shopExists(
                shopId
        )) {

            throw new IllegalArgumentException(
                    "Shop does not exist: " + shopId
            );
        }
    }


    private void ensureRelationshipDoesNotExist(
            UUID supplierId,
            UUID shopId
    ) {

        if (
                supplierShopRepository
                        .existsBySupplierIdAndShopId(
                                supplierId,
                                shopId
                        )
        ) {

            throw new SupplierShopAlreadyExistsException(
                    supplierId,
                    shopId
            );
        }
    }
}
