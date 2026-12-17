CREATE INDEX idx_courier_email
    ON couriers(email);

CREATE INDEX idx_driver_courier
    ON drivers(courier_id);

CREATE INDEX idx_vehicle_courier
    ON vehicles(courier_id);

CREATE INDEX idx_shipment_tracking
    ON shipments(tracking_number);

CREATE INDEX idx_shipment_status
    ON shipments(status);

CREATE INDEX idx_shipment_courier
    ON shipments(courier_id);

CREATE INDEX idx_delivery_status
    ON deliveries(status);

CREATE INDEX idx_delivery_driver
    ON deliveries(driver_id);

CREATE INDEX idx_delivery_vehicle
    ON deliveries(vehicle_id);

CREATE INDEX idx_return_status
    ON return_requests(status);

CREATE INDEX idx_notification_courier
    ON notifications(courier_id);

CREATE INDEX idx_notification_read
    ON notifications(read);