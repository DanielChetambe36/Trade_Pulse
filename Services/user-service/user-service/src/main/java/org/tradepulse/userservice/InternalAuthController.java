
package org.tradepulse.userservice;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

@RestController
@RequestMapping("/internal/auth")
@RequiredArgsConstructor
public class InternalAuthController {

    private final RevokedTokenRepository revokedTokenRepository;

    @Value("${internal.service-key}")
    private String internalServiceKey;

    @PostMapping("/token-status")
    public ResponseEntity<TokenStatusResponse> checkTokenStatus(
            @RequestHeader(
                    value = "X-Internal-Service-Key",
                    required = false
            ) String providedKey,
            @RequestBody TokenStatusRequest request
    ) {

        // Verify that the caller is an authorized internal service.
        if (providedKey == null || !MessageDigest.isEqual(
                internalServiceKey.getBytes(StandardCharsets.UTF_8),
                providedKey.getBytes(StandardCharsets.UTF_8)
        )) {
            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .build();
        }

        // Reject invalid requests.
        if (request == null ||
                request.tokenId() == null ||
                request.tokenId().isBlank()) {

            return ResponseEntity
                    .badRequest()
                    .build();
        }

        // Check the User Service revocation database.
        boolean revoked =
                revokedTokenRepository.existsByTokenId(
                        request.tokenId()
                );

        return ResponseEntity.ok(
                new TokenStatusResponse(revoked)
        );
    }
}
