package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.courier_service.dto.coverage.CoverageAreaRequest;
import org.tradepulse.courier_service.dto.coverage.CoverageAreaResponse;
import org.tradepulse.courier_service.entity.CoverageArea;
import org.tradepulse.courier_service.exception.CoverageAreaNotFoundException;
import org.tradepulse.courier_service.mapper.CoverageAreaMapper;
import org.tradepulse.courier_service.repository.CoverageAreaRepository;
import org.tradepulse.courier_service.service.CoverageAreaService;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class CoverageAreaServiceImpl implements CoverageAreaService {

    private final CoverageAreaRepository coverageAreaRepository;
    private final CoverageAreaMapper coverageAreaMapper;

    @Override
    public CoverageAreaResponse create(
            CoverageAreaRequest request
    ) {

        if (coverageAreaRepository
                .existsByCourierIdAndCountyIgnoreCaseAndTownIgnoreCase(
                        courierId,
                        request.getCounty(),
                        request.getTown())) {

            throw new DuplicateResourceException(
                    "Coverage area already exists."
            );
        }

        CoverageArea coverageArea =
                coverageAreaMapper.toEntity(request);

        coverageArea.setActive(true);

        coverageArea = coverageAreaRepository.save(coverageArea);

        return coverageAreaMapper.toResponse(coverageArea);
    }

    @Override
    public CoverageAreaResponse update(
            UUID id,
            CoverageAreaRequest request
    ) {

        CoverageArea coverageArea = findCoverageArea(id);

        coverageAreaMapper.updateEntity(
                request,
                coverageArea
        );

        coverageArea = coverageAreaRepository.save(coverageArea);

        return coverageAreaMapper.toResponse(coverageArea);
    }

    @Override
    @Transactional(readOnly = true)
    public CoverageAreaResponse get(UUID id) {

        return coverageAreaMapper.toResponse(
                findCoverageArea(id)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<CoverageAreaResponse> getAll() {

        return coverageAreaRepository.findAll()
                .stream()
                .map(coverageAreaMapper::toResponse)
                .toList();
    }

    @Override
    public void delete(UUID id) {

        CoverageArea coverageArea = findCoverageArea(id);

        coverageAreaRepository.delete(coverageArea);
    }

    private CoverageArea findCoverageArea(UUID id) {

        return coverageAreaRepository.findById(id)
                .orElseThrow(() ->
                        new CoverageAreaNotFoundException(
                                "Coverage area not found."
                        ));
    }

    public boolean servicesDestination(
            String county,
            String town
    ) {

        return coverageAreaRepository
                .findByCountyIgnoreCaseAndTownIgnoreCase(
                        county,
                        town
                )
                .isPresent();
    }

}
