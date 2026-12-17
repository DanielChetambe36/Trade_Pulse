package org.tradepulse.courier_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.courier_service.dto.returnrequest.ReturnRequestDto;
import org.tradepulse.courier_service.dto.returnrequest.ReturnResponse;
import org.tradepulse.courier_service.service.ReturnRequestService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/couriers/returns")
@RequiredArgsConstructor
public class ReturnRequestController {

    private final ReturnRequestService returnRequestService;

    @PostMapping
    public ResponseEntity<ReturnResponse> create(
            @Valid @RequestBody ReturnRequestDto request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(returnRequestService.create(request));
    }

    @PatchMapping("/{returnId}/complete")
    public ResponseEntity<ReturnResponse> complete(
            @PathVariable UUID returnId) {

        return ResponseEntity.ok(
                returnRequestService.complete(returnId));
    }

    @GetMapping("/{returnId}")
    public ResponseEntity<ReturnResponse> get(
            @PathVariable UUID returnId) {

        return ResponseEntity.ok(
                returnRequestService.get(returnId));
    }

    @GetMapping
    public ResponseEntity<List<ReturnResponse>> getAll() {

        return ResponseEntity.ok(
                returnRequestService.getAll());
    }

}
