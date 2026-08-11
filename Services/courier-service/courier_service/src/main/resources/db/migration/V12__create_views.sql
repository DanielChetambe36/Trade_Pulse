CREATE VIEW courier_dashboard_summary AS
SELECT
    courier_id,
    COUNT(*) AS total_shipments,
    SUM(shipping_cost) AS total_revenue
FROM shipments
GROUP BY courier_id;

CREATE VIEW driver_delivery_summary AS
SELECT
    driver_id,
    COUNT(*) AS deliveries_completed
FROM deliveries
WHERE status = 'DELIVERED'
GROUP BY driver_id;