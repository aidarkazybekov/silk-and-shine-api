CREATE TABLE testimonials (
    id              BIGSERIAL       PRIMARY KEY,
    author_name     VARCHAR(100)    NOT NULL,
    author_location VARCHAR(200),
    text            TEXT            NOT NULL,
    rating          INTEGER         DEFAULT 5,
    active          BOOLEAN         DEFAULT true,
    sort_order      INTEGER         DEFAULT 0,
    created_at      TIMESTAMP       NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP       NOT NULL DEFAULT NOW()
);

CREATE INDEX idx_testimonials_active ON testimonials (active);

INSERT INTO testimonials (author_name, author_location, text, rating, sort_order, active, updated_at) VALUES
('Sarah Johnson', 'Los Angeles, CA', 'Silk & Shine Studio did an amazing job cleaning my couch. It looks brand new! The team was professional, punctual, and the service was excellent. Highly recommend!', 5, 1, true, NOW()),
('Michael Chen', 'Beverly Hills, CA', 'I''ve used Silk & Shine Studio multiple times for my carpets and furniture. They always deliver exceptional results. The eco-friendly approach is a huge plus for my family.', 5, 2, true, NOW()),
('Emily Rodriguez', 'Santa Monica, CA', 'Fast, reliable, and affordable. Silk & Shine Studio cleaned my entire living room furniture set. The pricing was transparent with no hidden fees. Will definitely use again!', 5, 3, true, NOW()),
('David Kim', 'West Hollywood, CA', 'The mattress cleaning service from Silk & Shine Studio was outstanding. They removed years of stains and odors. My mattress feels and smells fresh again!', 5, 4, true, NOW());
