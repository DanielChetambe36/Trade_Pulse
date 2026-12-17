package org.tradepulse.order_service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.tradepulse.order_service.CreateOrderRequest;
import org.tradepulse.order_service.ValidateOrderRequest;
import org.tradepulse.order_service.ValidationResponse;
import org.tradepulse.order_service.ValidationService;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ValidationServiceImpl
        implements ValidationService {

    @Override
    public void validate(CreateOrderRequest request) {

        if (request.getItems() == null ||
                request.getItems().isEmpty()) {

            throw new IllegalArgumentException(
                    "Order must contain at least one item."
            );

        }

    }

    @Override
    public ValidationResponse validateCheckout(
            ValidateOrderRequest request
    ) {

        List<String> errors = new ArrayList<>();

        if (request.getItems() == null ||
                request.getItems().isEmpty()) {

            errors.add("Order contains no items.");

        }

        return ValidationResponse.builder()
                .valid(errors.isEmpty())
                .errors(errors)
                .build();

    }

}
