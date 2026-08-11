INSERT INTO categories (id, name, slug, active, created_at)
VALUES
    (gen_random_uuid(),'Food','food',true,NOW()),
    (gen_random_uuid(),'Beverages','beverages',true,NOW()),
    (gen_random_uuid(),'Electronics','electronics',true,NOW()),
    (gen_random_uuid(),'Health','health',true,NOW()),
    (gen_random_uuid(),'Beauty','beauty',true,NOW()),
    (gen_random_uuid(),'Household','household',true,NOW());