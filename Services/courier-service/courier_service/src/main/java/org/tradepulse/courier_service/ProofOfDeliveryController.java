package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.tradepulse.courier_service.dto.delivery.ProofOfDeliveryResponse;
import org.tradepulse.courier_service.service.ProofOfDeliveryService;

import java.util.UUID;

@RestController
@RequestMapping("/couriers/proof-of-delivery")
@RequiredArgsConstructor
public class ProofOfDeliveryController {

    private final ProofOfDeliveryService proofOfDeliveryService;

    @PostMapping("/{deliveryId}/photo")
    public ResponseEntity<ProofOfDeliveryResponse> uploadPhoto(
            @PathVariable UUID deliveryId,
            @RequestParam MultipartFile file) {

        return ResponseEntity.ok(
                proofOfDeliveryService.uploadPhoto(deliveryId, file));
    }

    @PostMapping("/{deliveryId}/signature")
    public ResponseEntity<ProofOfDeliveryResponse> uploadSignature(
            @PathVariable UUID deliveryId,
            @RequestParam MultipartFile file) {

        return ResponseEntity.ok(
                proofOfDeliveryService.uploadSignature(deliveryId, file));
    }

    @PostMapping("/{deliveryId}/verify-otp")
    public ResponseEntity<ProofOfDeliveryResponse> verifyOtp(
            @PathVariable UUID deliveryId,
            @RequestParam String otp) {

        return ResponseEntity.ok(
                proofOfDeliveryService.verifyOtp(deliveryId, otp));
    }

    @GetMapping("/{deliveryId}")
    public ResponseEntity<ProofOfDeliveryResponse> getProof(
            @PathVariable UUID deliveryId) {

        return ResponseEntity.ok(
                proofOfDeliveryService.getProof(deliveryId));
    }

}