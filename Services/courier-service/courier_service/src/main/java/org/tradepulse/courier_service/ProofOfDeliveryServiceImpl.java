package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import org.tradepulse.courier_service.dto.delivery.ProofOfDeliveryResponse;
import org.tradepulse.courier_service.entity.ProofOfDelivery;
import org.tradepulse.courier_service.exception.BadRequestException;
import org.tradepulse.courier_service.exception.DeliveryNotFoundException;
import org.tradepulse.courier_service.mapper.ProofOfDeliveryMapper;
import org.tradepulse.courier_service.repository.ProofOfDeliveryRepository;
import org.tradepulse.courier_service.service.ProofOfDeliveryService;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ProofOfDeliveryServiceImpl
        implements ProofOfDeliveryService {

    private final ProofOfDeliveryRepository repository;
    private final ProofOfDeliveryMapper mapper;

    @Override
    public ProofOfDeliveryResponse uploadPhoto(
            UUID deliveryId,
            MultipartFile file
    ) {

        ProofOfDelivery proof = getOrCreate(deliveryId);

        /*
         * TODO
         * Upload to File Service / MinIO / AWS S3
         */

        proof.setPhotoUrl(
                "/uploads/pod/photos/" +
                        file.getOriginalFilename()
        );

        repository.save(proof);

        return mapper.toResponse(proof);
    }

    @Override
    public ProofOfDeliveryResponse uploadSignature(
            UUID deliveryId,
            MultipartFile file
    ) {

        ProofOfDelivery proof = getOrCreate(deliveryId);

        proof.setSignatureUrl(
                "/uploads/pod/signatures/" +
                        file.getOriginalFilename()
        );

        repository.save(proof);

        return mapper.toResponse(proof);
    }

    @Override
    public ProofOfDeliveryResponse verifyOtp(
            UUID deliveryId,
            String otp
    ) {

        ProofOfDelivery proof = repository
                .findByDeliveryId(deliveryId)
                .orElseThrow(() ->
                        new DeliveryNotFoundException(
                                "Proof of delivery not found."
                        ));

        /*
         * Replace with Redis/database validation.
         */

        if(!proof.getOtpCode().equals(otp)){
            throw new BadRequestException(
                    "Invalid OTP."
            );
        }

        delivery.setStatus(
                DeliveryStatus.DELIVERED
        );

        proof.setOtpVerified(true);

        proof.setDeliveredAt(LocalDateTime.now());

        proof.setOtpVerified(true);

        repository.save(proof);

        return mapper.toResponse(proof);
    }

    @Override
    @Transactional(readOnly = true)
    public ProofOfDeliveryResponse getProof(
            UUID deliveryId
    ) {

        ProofOfDelivery proof =
                repository.findByDeliveryId(deliveryId)
                        .orElseThrow(() ->
                                new DeliveryNotFoundException(
                                        "Proof of delivery not found."
                                ));

        return mapper.toResponse(proof);
    }

    private ProofOfDelivery getOrCreate(
            UUID deliveryId
    ) {

        return repository.findByDeliveryId(deliveryId)
                .orElseGet(() -> {

                    ProofOfDelivery proof =
                            new ProofOfDelivery();

                    proof.setDeliveryId(deliveryId);

                    proof.setOtpVerified(false);

                    return repository.save(proof);
                });

    }

    @Component
    public class OTPGenerator {

        public String generate() {

            return String.valueOf(
                    ThreadLocalRandom.current()
                            .nextInt(100000,999999)
            );

        }

    }

}
