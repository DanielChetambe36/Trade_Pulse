package org.tradepulse.courier_service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.tradepulse.courier_service.dto.auth.CourierRegistrationRequest;
import org.tradepulse.courier_service.dto.courier.*;

import java.util.UUID;

public interface CourierService {

    CourierResponse register(CourierRegistrationRequest request);

    CourierResponse getCourier(UUID courierId);

    Page<CourierResponse> getCouriers(Pageable pageable);

    CourierProfileResponse getProfile();

    CourierResponse updateProfile(CourierRequest request);

    CourierResponse verifyCourier(UUID courierId);

    CourierResponse updateAvailability(AvailabilityRequest request);

    CourierResponse updateLocation(LocationRequest request);

    CourierDashboardResponse getDashboard();

    CourierAnalyticsResponse getAnalytics();

}
