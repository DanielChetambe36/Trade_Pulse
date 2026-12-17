package org.tradePulse.cartService;

import lombok.Builder;
import lombok.Getter;

import java.io.Serializable;
import java.util.UUID;

@Getter
@Builder
public class JwtUserPrincipal implements Serializable {

    private UUID userId;

    private String username;

    private String email;

    private String role;

}
