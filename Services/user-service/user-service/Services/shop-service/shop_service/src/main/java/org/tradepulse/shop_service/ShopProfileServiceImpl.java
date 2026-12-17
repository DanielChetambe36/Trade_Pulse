package org.tradepulse.shop_service;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
@Transactional
public class ShopProfileServiceImpl implements ShopProfileService {

    private final ShopRepository shopRepository;

    private final ShopVerificationRepository verificationRepository;

    private final ShopDocumentRepository documentRepository;

    private final ShopMapper shopMapper;

    private final ShopVerificationMapper verificationMapper;

    private final StorageService storageService;

    @Override
    @Transactional(readOnly = true)
    public ShopProfileResponse getCurrentShop() {

        Long ownerId = SecurityUtils.getCurrentUserId();

        Shop shop = shopRepository
                .findByOwnerId(ownerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Shop"));

        return ShopProfileResponse.builder()
                .shop(shopMapper.toResponse(shop))
                .verificationStatus(
                        shop.getVerification()
                                .getStatus()
                                .name()
                )
                .build();
    }

    @Override
    public void changePassword(ChangePasswordRequest request) {

        // TODO: Implement password change logic

        throw new UnsupportedOperationException(
                "Change password not implemented yet."
        );
    }

    @Override
    public ShopProfileResponse updateProfile(
            UpdateShopRequest request) {

        Long ownerId = SecurityUtils.getCurrentUserId();

        Shop shop = shopRepository
                .findByOwnerId(ownerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Shop"));

        shopMapper.updateEntity(request, shop);

        Shop saved = shopRepository.save(shop);

        return ShopProfileResponse.builder()
                .shop(shopMapper.toResponse(saved))
                .verificationStatus(
                        saved.getVerification()
                                .getStatus()
                                .name()
                )
                .build();
    }

    @Override
    public VerificationResponse verifyShop(
            VerificationRequest request) {

        Long ownerId = SecurityUtils.getCurrentUserId();

        Shop shop = shopRepository
                .findByOwnerId(ownerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Shop"));

        ShopVerification verification =
                verificationMapper.toEntity(request);

        verification.setShop(shop);

        verificationRepository.save(verification);

        return VerificationResponse.builder()
                .shopId(shop.getId())
                .status("PENDING")
                .message("Verification submitted successfully.")
                .build();
    }

    @Override
    public ShopResponse uploadLogo(
            MultipartFile file) {

        Long ownerId = SecurityUtils.getCurrentUserId();

        Shop shop = shopRepository
                .findByOwnerId(ownerId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Shop"));

        String logoUrl =
                storageService.upload(file);

        shop.setLogoUrl(logoUrl);

        shopRepository.save(shop);

        return shopMapper.toResponse(shop);
    }

}
