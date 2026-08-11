package org.tradepulse.order_service;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ValidationResponse {

    private boolean valid;

    private List<String> errors;

}
