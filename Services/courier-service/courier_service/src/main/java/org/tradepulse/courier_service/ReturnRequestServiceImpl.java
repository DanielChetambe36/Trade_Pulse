package org.tradepulse.courier_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.tradepulse.courier_service.dto.returnrequest.ReturnRequestDto;
import org.tradepulse.courier_service.dto.returnrequest.ReturnResponse;
import org.tradepulse.courier_service.entity.ReturnRequest;
import org.tradepulse.courier_service.enums.ReturnStatus;
import org.tradepulse.courier_service.exception.ReturnRequestNotFoundException;
import org.tradepulse.courier_service.mapper.ReturnRequestMapper;
import org.tradepulse.courier_service.repository.ReturnRequestRepository;
import org.tradepulse.courier_service.service.ReturnRequestService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class ReturnRequestServiceImpl implements ReturnRequestService {

    private final ReturnRequestRepository returnRequestRepository;
    private final ReturnRequestMapper returnRequestMapper;

    @Override
    public ReturnResponse create(ReturnRequestDto request) {

        ReturnRequest entity = returnRequestMapper.toEntity(request);

        entity.setReturnTrackingNumber(
                returnTrackingGenerator.generate()
        );

        entity.setStatus(ReturnStatus.REQUESTED);
        entity.setRequestedAt(LocalDateTime.now());

        entity = returnRequestRepository.save(entity);

        return returnRequestMapper.toResponse(entity);
    }

    @Override
    public ReturnResponse complete(UUID id) {

        ReturnRequest entity = findReturnRequest(id);

        entity.setStatus(ReturnStatus.COMPLETED);
        entity.setCompletedAt(LocalDateTime.now());

        entity = returnRequestRepository.save(entity);

        return returnRequestMapper.toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public ReturnResponse get(UUID id) {

        return returnRequestMapper.toResponse(
                findReturnRequest(id)
        );
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReturnResponse> getAll() {

        return returnRequestRepository.findAll()
                .stream()
                .map(returnRequestMapper::toResponse)
                .toList();
    }

    private ReturnRequest findReturnRequest(UUID id) {

        return returnRequestRepository.findById(id)
                .orElseThrow(() ->
                        new ReturnRequestNotFoundException(
                                "Return request not found."
                        ));
    }

    @Component
    public class ReturnTrackingGenerator {

        public String generate() {

            return "RTR-"
                    + UUID.randomUUID()
                    .toString()
                    .substring(0,8)
                    .toUpperCase();
        }

    }

}
