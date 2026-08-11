package org.tradepulse.courier_service;

import org.tradepulse.courier_service.dto.coverage.*;

import java.util.List;
import java.util.UUID;

public interface CoverageAreaService {

    CoverageAreaResponse create(CoverageAreaRequest request);

    CoverageAreaResponse update(UUID id, CoverageAreaRequest request);

    CoverageAreaResponse get(UUID id);

    List<CoverageAreaResponse> getAll();

    void delete(UUID id);

}
