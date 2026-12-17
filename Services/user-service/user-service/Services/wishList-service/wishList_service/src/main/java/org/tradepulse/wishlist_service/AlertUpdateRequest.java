package org.tradepulse.wishlist_service;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AlertUpdateRequest {

    @NotNull
    private Boolean enabled;
}
