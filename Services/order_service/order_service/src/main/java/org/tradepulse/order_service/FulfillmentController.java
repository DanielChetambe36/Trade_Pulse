package org.tradepulse.order_service;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/orders/{orderId}/fulfillment-groups")
@RequiredArgsConstructor
public class FulfillmentController {

    private final FulfillmentService fulfillmentService;

    @GetMapping
    public List<FulfillmentGroupResponse> groups(
            @PathVariable UUID orderId
    ) {
        return fulfillmentService.getGroups(orderId);
    }

    @PutMapping("/{groupId}")
    public FulfillmentGroupResponse updateStatus(
            @PathVariable UUID orderId,
            @PathVariable UUID groupId,
            @RequestBody FulfillmentStatusRequest request
    ) {
        return fulfillmentService.updateStatus(
                orderId,
                groupId,
                request
        );
    }

    @PostMapping("/assign-courier")
    public void assignCourier(
            @PathVariable UUID orderId,
            @RequestBody CourierAssignmentRequest request
    ) {
        fulfillmentService.assignCourier(
                orderId,
                request
        );
    }

}
