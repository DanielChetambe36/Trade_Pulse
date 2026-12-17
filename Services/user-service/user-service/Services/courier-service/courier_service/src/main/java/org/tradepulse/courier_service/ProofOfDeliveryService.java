package org.tradepulse.courier_service;

import org.springframework.web.multipart.MultipartFile;
import org.tradepulse.courier_service.dto.delivery.ProofOfDeliveryResponse;

import java.util.UUID;

public interface ProofOfDeliveryService {

    ProofOfDeliveryResponse uploadPhoto(
            UUID deliveryId,
            MultipartFile file
    );

    ProofOfDeliveryResponse uploadSignature(
            UUID deliveryId,
            MultipartFile file
    );

    ProofOfDeliveryResponse verifyOtp(
            UUID deliveryId,
            String otp
    );

    ProofOfDeliveryResponse getProof(UUID deliveryId);

}
