package org.tradepulse.supplier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.supplier_service.UserServiceClient;
import org.tradepulse.supplier_service.UserLoginRequest;
import org.tradepulse.supplier_service.UserLoginResponse;
import org.tradepulse.supplier_service.UserRegistrationRequest;
import org.tradepulse.supplier_service.UserRegistrationResponse;
import org.tradepulse.supplier_service.SupplierAuthResponse;
import org.tradepulse.supplier_service.SupplierLoginRequest;
import org.tradepulse.supplier_service.SupplierRegisterRequest;
import org.tradepulse.supplier_service.SupplierResponse;
import org.tradepulse.supplier_service.Supplier;
import org.tradepulse.supplier_service.SupplierAlreadyExistsException;
import org.tradepulse.supplier_service.SupplierMapper;
import org.tradepulse.supplier_service.SupplierRepository;

@Service
@RequiredArgsConstructor
public class SupplierAuthService {

    private final SupplierRepository supplierRepository;
    private final SupplierMapper supplierMapper;
    private final UserServiceClient userServiceClient;


    /*
     * ==========================================================
     * REGISTER SUPPLIER
     * ==========================================================
     */

    @Transactional
    public SupplierAuthResponse register(
            SupplierRegisterRequest request
    ) {

        if (supplierRepository.existsByBusinessNameIgnoreCase(
                request.getBusinessName()
        )) {
            throw new SupplierAlreadyExistsException(
                    "A supplier with this business name already exists"
            );
        }

        /*
         * ------------------------------------------------------
         * Create platform user
         * ------------------------------------------------------
         */

        UserRegistrationRequest userRequest =
                UserRegistrationRequest.builder()
                        .email(request.getEmail())
                        .phone(request.getPhone())
                        .password(request.getPassword())
                        .role("SUPPLIER")
                        .build();

        UserRegistrationResponse userResponse =
                userServiceClient.registerUser(userRequest);


        /*
         * ------------------------------------------------------
         * Create supplier profile
         * ------------------------------------------------------
         */

        Supplier supplier = Supplier.builder()
                .userId(userResponse.getId())
                .businessName(request.getBusinessName())
                .registrationNumber(
                        request.getRegistrationNumber()
                )
                .businessType(
                        request.getBusinessType()
                )
                .description(
                        request.getDescription()
                )
                .phone(request.getPhone())
                .email(request.getEmail())
                .website(request.getWebsite())
                .status(Supplier.SupplierStatus.PENDING)
                .verificationStatus(
                        Supplier.SupplierVerificationStatus.UNVERIFIED
                )
                .build();

        Supplier savedSupplier =
                supplierRepository.save(supplier);

        /*
         * ------------------------------------------------------
         * Return supplier profile
         *
         * Registration does not automatically authenticate yet.
         * ------------------------------------------------------
         */

        return SupplierAuthResponse.builder()
                .supplier(
                        supplierMapper.toResponse(savedSupplier)
                )
                .build();
    }


    /*
     * ==========================================================
     * LOGIN
     * ==========================================================
     */

    public SupplierAuthResponse login(
            SupplierLoginRequest request
    ) {

        UserLoginResponse userResponse =
                userServiceClient.login(
                        UserLoginRequest.builder()
                                .email(request.getEmail())
                                .password(request.getPassword())
                                .build()
                );

        Supplier supplier =
                supplierRepository
                        .findByUserId(userResponse.getUserId())
                        .orElseThrow(() ->
                                new SupplierProfileNotFoundException(
                                        userResponse.getUserId()
                                )
                        );

        return SupplierAuthResponse.builder()
                .token(userResponse.getToken())
                .refreshToken(
                        userResponse.getRefreshToken()
                )
                .supplier(
                        supplierMapper.toResponse(supplier)
                )
                .build();
    }
}