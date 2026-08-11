package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.courier_service.dto.rate.ShippingRateRequest;
import org.tradepulse.courier_service.dto.rate.ShippingRateResponse;
import org.tradepulse.courier_service.entity.ShippingRate;
import org.tradepulse.courier_service.exception.DuplicateResourceException;
import org.tradepulse.courier_service.exception.ShippingRateNotFoundException;
import org.tradepulse.courier_service.mapper.ShippingRateMapper;
import org.tradepulse.courier_service.repository.ShippingRateRepository;
import org.tradepulse.courier_service.service.ShippingRateService;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ShippingRateServiceImpl implements ShippingRateService {

    private final ShippingRateRepository shippingRateRepository;
    private final ShippingRateMapper shippingRateMapper;

    @Override
    public ShippingRateResponse createRate(ShippingRateRequest request) {

        shippingRateRepository.findByNameAndRegion(
                request.getName(),
                request.getRegion()
        ).ifPresent(rate -> {
            throw new DuplicateResourceException(
                    "Shipping rate already exists."
            );
        });

        ShippingRate rate = shippingRateMapper.toEntity(request);
        rate.setActive(true);

        rate = shippingRateRepository.save(rate);

        return shippingRateMapper.toResponse(rate);
    }

    @Override
    public ShippingRateResponse updateRate(
            UUID id,
            ShippingRateRequest request
    ) {

        ShippingRate rate = findRate(id);

        shippingRateMapper.updateEntity(request, rate);

        rate = shippingRateRepository.save(rate);

        return shippingRateMapper.toResponse(rate);
    }

    @Override
    @Transactional(readOnly = true)
    public ShippingRateResponse getRate(UUID id) {

        return shippingRateMapper.toResponse(
                findRate(id)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<ShippingRateResponse> getRates() {

        return shippingRateRepository.findAll()
                .stream()
                .map(shippingRateMapper::toResponse)
                .toList();
    }

    @Override
    public void deleteRate(UUID id) {

        ShippingRate rate = findRate(id);

        shippingRateRepository.delete(rate);
    }

    private ShippingRate findRate(UUID id) {

        return shippingRateRepository.findById(id)
                .orElseThrow(() ->
                        new ShippingRateNotFoundException(
                                "Shipping rate not found."
                        ));
    }

}