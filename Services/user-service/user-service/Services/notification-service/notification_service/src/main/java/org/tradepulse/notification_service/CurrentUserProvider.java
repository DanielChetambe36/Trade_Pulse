package org.tradepulse.notification_service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class CurrentUserProvider {

    public UUID getUserId() {

        Authentication authentication =
                SecurityContextHolder
                        .getContext()
                        .getAuthentication();

        if (authentication == null) {
            throw new IllegalStateException(
                    "No authenticated user found"
            );
        }

        /*
         * The exact principal implementation should match
         * tradepulse-security-starter.
         *
         * For now we support a UUID principal/string.
         */

        Object principal =
                authentication.getPrincipal();

        if (principal instanceof UUID uuid) {
            return uuid;
        }

        if (principal instanceof String value) {
            try {
                return UUID.fromString(value);
            } catch (IllegalArgumentException ignored) {
                // Continue below.
            }
        }

        /*
         * If your security starter exposes a custom principal,
         * we will adapt this section to that principal.
         */

        throw new IllegalStateException(
                "Unable to determine authenticated user ID"
        );
    }
}
