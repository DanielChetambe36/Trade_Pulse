package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.courier_service.dto.delivery.DeliveryResponse;
import org.tradepulse.courier_service.entity.Delivery;
import org.tradepulse.courier_service.enums.DeliveryStatus;
import org.tradepulse.courier_service.exception.DeliveryNotFoundException;
import org.tradepulse.courier_service.mapper.DeliveryMapper;
import org.tradepulse.courier_service.repository.DeliveryRepository;
import org.tradepulse.courier_service.service.DeliveryService;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class DeliveryServiceImpl implements DeliveryService {

    private final DeliveryRepository deliveryRepository;
    private final DeliveryMapper deliveryMapper;

    @Override
    public DeliveryResponse acceptDelivery(UUID deliveryId) {

        Delivery delivery = findDelivery(deliveryId);

        validateTransition(
                delivery.getStatus(),
                DeliveryStatus.ACCEPTED
        );

        delivery.setStatus(DeliveryStatus.ACCEPTED);

        return deliveryMapper.toResponse(
                deliveryRepository.save(delivery)
        );
    }

    @Override
    public DeliveryResponse rejectDelivery(UUID deliveryId) {

        Delivery delivery = findDelivery(deliveryId);

        validateTransition(
                delivery.getStatus(),
                DeliveryStatus.FAILED
        );

        delivery.setStatus(DeliveryStatus.FAILED);

        return deliveryMapper.toResponse(
                deliveryRepository.save(delivery)
        );
    }

    @Override
    public DeliveryResponse pickup(UUID deliveryId) {

        Delivery delivery = findDelivery(deliveryId);

        validateTransition(
                delivery.getStatus(),
                DeliveryStatus.PICKED_UP
        );

        delivery.setStatus(DeliveryStatus.PICKED_UP);

        return deliveryMapper.toResponse(
                deliveryRepository.save(delivery)
        );
    }

    @Override
    public DeliveryResponse inTransit(UUID deliveryId) {

        Delivery delivery = findDelivery(deliveryId);

        validateTransition(
                delivery.getStatus(),
                DeliveryStatus.IN_TRANSIT
        );

        delivery.setStatus(DeliveryStatus.IN_TRANSIT);

        return deliveryMapper.toResponse(
                deliveryRepository.save(delivery)
        );
    }

    @Override
    public DeliveryResponse deliver(UUID deliveryId) {

        Delivery delivery = findDelivery(deliveryId);

        validateTransition(
                delivery.getStatus(),
                DeliveryStatus.DELIVERED
        );

        delivery.setStatus(DeliveryStatus.DELIVERED);

        return deliveryMapper.toResponse(
                deliveryRepository.save(delivery)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DeliveryResponse> assignedDeliveries(
            Pageable pageable
    ) {

        return deliveryRepository.findAll(pageable)
                .map(deliveryMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<DeliveryResponse> deliveryHistory(
            Pageable pageable
    ) {

        return deliveryRepository.findAll(pageable)
                .map(deliveryMapper::toResponse);
    }

    private Delivery findDelivery(UUID id) {

        return deliveryRepository.findById(id)
                .orElseThrow(() ->
                        new DeliveryNotFoundException(
                                "Delivery not found."
                        ));
    }

    /**
     * Prevent invalid state transitions.
     */
    private void validateTransition(
            DeliveryStatus current,
            DeliveryStatus target
    ) {

        switch (current) {

            case ASSIGNED -> {
                if (target != DeliveryStatus.ACCEPTED &&
                        target != DeliveryStatus.FAILED) {
                    throw new IllegalStateException(
                            "Delivery must be accepted or rejected first."
                    );
                }
            }

            case ACCEPTED -> {
                if (target != DeliveryStatus.PICKED_UP) {
                    throw new IllegalStateException(
                            "Delivery must be picked up."
                    );
                }
            }

            case PICKED_UP -> {
                if (target != DeliveryStatus.IN_TRANSIT) {
                    throw new IllegalStateException(
                            "Package must enter transit."
                    );
                }
            }

            case IN_TRANSIT -> {
                if (target != DeliveryStatus.DELIVERED) {
                    throw new IllegalStateException(
                            "Package must be delivered."
                    );
                }
            }

            case DELIVERED,
                 CANCELLED,
                 FAILED ->
                    throw new IllegalStateException(
                            "Delivery has already been completed."
                    );

            default -> { }
        }
    }

}
