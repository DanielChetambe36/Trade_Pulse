package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.courier_service.dto.shipment.*;
import org.tradepulse.courier_service.entity.Shipment;
import org.tradepulse.courier_service.enums.ShipmentStatus;
import org.tradepulse.courier_service.exception.ShipmentNotFoundException;
import org.tradepulse.courier_service.mapper.ShipmentMapper;
import org.tradepulse.courier_service.repository.ShipmentRepository;
import org.tradepulse.courier_service.service.ShipmentService;
import org.tradepulse.courier_service.util.TrackingNumberGenerator;

import java.math.BigDecimal;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ShipmentServiceImpl implements ShipmentService {

    private final ShipmentRepository shipmentRepository;
    private final ShipmentMapper shipmentMapper;
    private final TrackingNumberGenerator trackingNumberGenerator;
    private final ShippingRateService shippingRateService;

    @Override
    public ShipmentResponse createShipment(ShipmentRequest request) {

        Shipment shipment = shipmentMapper.toEntity(request);

        shipment.setTrackingNumber(
                trackingNumberGenerator.generate()
        );

        shipment.setStatus(ShipmentStatus.CREATED);

        shipment.setShippingCost(
                calculateCost(
                        request.getWeightKg()
                )
        );

        shipment = shipmentRepository.save(shipment);

        return shipmentMapper.toResponse(shipment);
    }

    @Override
    @Transactional(readOnly = true)
    public ShipmentResponse getShipment(UUID shipmentId) {

        Shipment shipment = shipmentRepository.findById(shipmentId)
                .orElseThrow(() ->
                        new ShipmentNotFoundException(
                                "Shipment not found."
                        ));

        return shipmentMapper.toResponse(shipment);
    }

    @Override
    @Transactional(readOnly = true)
    public ShipmentResponse trackShipment(
            String trackingNumber
    ) {

        Shipment shipment = shipmentRepository
                .findByTrackingNumber(trackingNumber)
                .orElseThrow(() ->
                        new ShipmentNotFoundException(
                                "Shipment not found."
                        ));

        return shipmentMapper.toResponse(shipment);
    }

    @Override
    public ShipmentResponse cancelShipment(UUID shipmentId) {

        Shipment shipment = shipmentRepository.findById(shipmentId)
                .orElseThrow(() ->
                        new ShipmentNotFoundException(
                                "Shipment not found."
                        ));

        shipment.setStatus(
                ShipmentStatus.CANCELLED
        );

        return shipmentMapper.toResponse(
                shipmentRepository.save(shipment)
        );
    }

    @Override
    public ShippingCostResponse calculateShipping(
            ShippingCalculationRequest request
    ) {

        ShippingRate rate =
                shippingRateRepository
                        .findFirstByRegionAndActiveTrue(
                                request.getDestination()
                        )
                        .orElseThrow(() ->
                                new ShippingRateNotFoundException(
                                        "No shipping rate configured."
                                ));

        BigDecimal distanceCharge =
                rate.getPricePerKm()
                        .multiply(BigDecimal.valueOf(request.getDistanceKm()));

        BigDecimal weightCharge =
                rate.getPricePerKg()
                        .multiply(BigDecimal.valueOf(request.getWeightKg()));

        BigDecimal total =
                rate.getBasePrice()
                        .add(distanceCharge)
                        .add(weightCharge);
        return ShippingCostResponse.builder()
                .basePrice(base)
                .distanceCharge(distanceCharge)
                .weightCharge(weightCharge)
                .totalCost(total)
                .build();
    }

    @Override
    public DeliveryEstimateResponse estimateDelivery(
            ShippingEstimateRequest request
    ) {

        int hours =
                (int) Math.ceil(
                        request.getDistanceKm() / 40
                );

        return DeliveryEstimateResponse.builder()
                .estimatedHours(hours)
                .estimatedMinutes(hours * 60)
                .estimatedArrival(
                        hours + " hours"
                )
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<ShipmentResponse> getShipmentHistory(
            Pageable pageable
    ) {

        return shipmentRepository.findAll(pageable)
                .map(shipmentMapper::toResponse);
    }

    private BigDecimal calculateCost(
            Double weight
    ) {

        return BigDecimal.valueOf(250)
                .add(
                        BigDecimal.valueOf(weight)
                                .multiply(
                                        BigDecimal.valueOf(20)
                                )
                );
    }

}
