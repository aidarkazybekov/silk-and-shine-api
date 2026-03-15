CREATE TABLE service_items (
    id              BIGSERIAL       PRIMARY KEY,
    title           VARCHAR(100)    NOT NULL,
    description     TEXT,
    price_min       DECIMAL(10,2),
    price_max       DECIMAL(10,2),
    duration_min    INTEGER,
    duration_max    INTEGER,
    image_url       VARCHAR(500),
    sort_order      INTEGER         DEFAULT 0,
    active          BOOLEAN         DEFAULT true,
    created_at      TIMESTAMP       NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP       NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_service_items_active ON service_items (active);
CREATE INDEX idx_service_items_sort ON service_items (sort_order);

-- Seed with existing hardcoded services
INSERT INTO service_items (title, description, price_min, price_max, duration_min, duration_max, sort_order, active, updated_at) VALUES
    ('Chairs & Armchairs', 'Professional deep cleaning for all types of chairs and armchairs', 15.00, 50.00, 10, 30, 1, true, NOW()),
    ('Regular Couch/Loveseat', 'Thorough cleaning for standard couches and loveseats', 80.00, 160.00, 30, 80, 2, true, NOW()),
    ('L-Shape Couch', 'Complete cleaning service for L-shaped sectional couches', 160.00, 240.00, 50, 100, 3, true, NOW()),
    ('U-Shape Couch', 'Full deep cleaning for U-shaped sectional couches', 250.00, 360.00, 80, 130, 4, true, NOW()),
    ('Mattress', 'Deep cleaning and sanitization for mattresses of all sizes', 100.00, 170.00, 30, 90, 5, true, NOW()),
    ('1 Room Rug/Carpet', 'Professional rug and carpet cleaning per room', 50.00, 160.00, 30, 90, 6, true, NOW());
