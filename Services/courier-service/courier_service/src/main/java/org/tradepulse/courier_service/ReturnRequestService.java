package org.tradepulse.courier_service;

import org.tradepulse.courier_service.dto.returnrequest.*;

import java.util.List;
import java.util.UUID;

public interface ReturnRequestService {

    ReturnResponse create(ReturnRequestDto request);

    ReturnResponse complete(UUID id);

    ReturnResponse get(UUID id);

    List<ReturnResponse> getAll();

}
