INSERT INTO shipping_rates
(
    name,
    region,
    base_price,
    price_per_km,
    price_per_kg,
    express_multiplier,
    fragile_multiplier,
    oversized_multiplier,
    active
)
VALUES
    (
        'Default Kenya Rate',
        'Kenya',
        250.00,
        15.00,
        25.00,
        1.50,
        1.20,
        1.40,
        TRUE
    );