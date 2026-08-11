package org.tradepulse.courier_service;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tradepulse.courier_service.dto.coverage.CoverageAreaRequest;
import org.tradepulse.courier_service.dto.coverage.CoverageAreaResponse;
import org.tradepulse.courier_service.service.CoverageAreaService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/couriers/coverage-areas")
@RequiredArgsConstructor
public class CoverageAreaController {

    private final CoverageAreaService coverageAreaService;

    @PostMapping
    public ResponseEntity<CoverageAreaResponse> create(
            @Valid @RequestBody CoverageAreaRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(coverageAreaService.create(request));
    }

    @PutMapping("/{coverageId}")
    public ResponseEntity<CoverageAreaResponse> update(
            @PathVariable UUID coverageId,
            @Valid @RequestBody CoverageAreaRequest request) {

        return ResponseEntity.ok(
                coverageAreaService.update(coverageId, request));
    }

    @GetMapping("/{coverageId}")
    public ResponseEntity<CoverageAreaResponse> get(
            @PathVariable UUID coverageId) {

        return ResponseEntity.ok(
                coverageAreaService.get(coverageId));
    }

    @GetMapping
    public ResponseEntity<List<CoverageAreaResponse>> getAll() {

        return ResponseEntity.ok(
                coverageAreaService.getAll());
    }

    @DeleteMapping("/{coverageId}")
    public ResponseEntity<Void> delete(
            @PathVariable UUID coverageId) {

        coverageAreaService.delete(coverageId);

        return ResponseEntity.noContent().build();
    }

}