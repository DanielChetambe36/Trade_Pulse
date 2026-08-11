import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.tradepulse.order_service.ShipmentResponse;
import org.tradepulse.order_service.ShipmentService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/orders/{orderId}/shipments")
@RequiredArgsConstructor
public class ShipmentController {

    private final ShipmentService shipmentService;

    @GetMapping
    public List<ShipmentResponse> getShipments(
            @PathVariable UUID orderId
    ) {
        return shipmentService.getShipments(orderId);
    }

    @GetMapping("/{shipmentId}")
    public ShipmentResponse getShipment(
            @PathVariable UUID orderId,
            @PathVariable UUID shipmentId
    ) {
        return shipmentService.getShipment(
                orderId,
                shipmentId
        );
    }

}