package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.courier_service.dto.auth.CourierRegistrationRequest;
import org.tradepulse.courier_service.dto.courier.*;
import org.tradepulse.courier_service.entity.Courier;
import org.tradepulse.courier_service.enums.AvailabilityStatus;
import org.tradepulse.courier_service.enums.CourierStatus;
import org.tradepulse.courier_service.mapper.CourierMapper;
import org.tradepulse.courier_service.repository.CourierRepository;
import org.tradepulse.courier_service.service.CourierService;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class CourierServiceImpl implements CourierService {

    private final CourierRepository courierRepository;
    private final CourierMapper courierMapper;

    @Override
    public CourierResponse register(CourierRegistrationRequest request) {

        if (courierRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException(
                    "A courier with email " + request.getEmail() + " already exists."
            );
        }

        Courier courier = Courier.builder()
                .companyName(request.getCompanyName())
                .contactPerson(request.getContactPerson())
                .email(request.getEmail())
                .phoneNumber(request.getPhoneNumber())
                .verified(false)
                .status(CourierStatus.PENDING)
                .availability(AvailabilityStatus.OFFLINE)
                .averageRating(0.0)
                .totalDeliveries(0)
                .build();

        courier = courierRepository.save(courier);

        return courierMapper.toResponse(courier);
    }

    @Override
    @Transactional(readOnly = true)
    public CourierResponse getCourier(UUID courierId) {

        Courier courier = courierRepository.findById(courierId)
                .orElseThrow(() ->
        throw new CourierNotFoundException("Courier not found.");

        return courierMapper.toResponse(courier);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourierResponse> getCouriers(Pageable pageable) {

        return courierRepository.findAll(pageable)
                .map(courierMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public CourierProfileResponse getProfile() {

        throw new UnsupportedOperationException(
                "Implement current authenticated courier lookup."
        );
    }

    @Override
    public CourierResponse updateProfile(CourierRequest request) {

        throw new UnsupportedOperationException(
                "Implement authenticated profile update."
        );
    }

    @Override
    public CourierResponse verifyCourier(UUID courierId) {

        Courier courier = courierRepository.findById(courierId)
                .orElseThrow(() ->
                        new RuntimeException("Courier not found"));

        courier.setVerified(true);
        courier.setStatus(CourierStatus.VERIFIED);

        return courierMapper.toResponse(
                courierRepository.save(courier)
        );
    }

    @Override
    public CourierResponse updateAvailability(
            AvailabilityRequest request
    ) {

        throw new UnsupportedOperationException(
                "Implement authenticated courier availability."
        );
    }

    @Override
    public CourierResponse updateLocation(
            LocationRequest request
    ) {

        throw new UnsupportedOperationException(
                "Implement authenticated courier location."
        );
    }

    @Override
    @Transactional(readOnly = true)
    public CourierDashboardResponse getDashboard() {

        return CourierDashboardResponse.builder()
                .totalDeliveries(0)
                .activeDeliveries(0)
                .completedDeliveries(0)
                .cancelledDeliveries(0)
                .averageRating(0.0)
                .earningsToday(0.0)
                .earningsThisMonth(0.0)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public CourierAnalyticsResponse getAnalytics() {

        return CourierAnalyticsResponse.builder()
                .totalShipments(0)
                .completedShipments(0)
                .failedShipments(0)
                .averageDeliveryTime(0.0)
                .averageRating(0.0)
                .totalRevenue(0.0)
                .build();
    }

}