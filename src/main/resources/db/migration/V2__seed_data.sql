-- Default admin user (password: admin — MUST be changed on first login)
-- BCrypt hash for "admin"
INSERT INTO admin_users (username, password_hash, email) VALUES
('admin', '$2a$10$N9qo8uLOickgx2ZMRZoMyeIjZAgcfl7p92ldGxad68LJZdL17lhWy', 'admin@silkandshine.com');

-- Services (from current website)
INSERT INTO service_items (title, price_min, price_max, duration, description, sort_order) VALUES
('Sofa Cleaning', 80, 200, '1-2 hours', 'Professional dry cleaning for all sofa types', 1),
('Carpet Cleaning', 60, 180, '1-3 hours', 'Deep cleaning for carpets and rugs', 2),
('Mattress Cleaning', 70, 150, '1-2 hours', 'Thorough mattress sanitization and cleaning', 3),
('Chair Cleaning', 40, 100, '30-60 min', 'Professional cleaning for all chair types', 4),
('Curtain Cleaning', 50, 120, '1-2 hours', 'Gentle cleaning for curtains and drapes', 5),
('Auto Interior', 100, 250, '2-3 hours', 'Complete car interior deep cleaning', 6);

-- Testimonials (from current website)
INSERT INTO testimonials (author_name, author_location, text, sort_order) VALUES
('Sarah M.', 'Los Angeles, CA', 'Absolutely amazing service! They cleaned our family sofa that I thought was beyond saving. It looks brand new now. The team was professional, on time, and very careful with our furniture.', 1),
('David K.', 'Beverly Hills, CA', 'I''ve tried several cleaning services in LA, and Silk & Shine is by far the best. They cleaned all our office carpets overnight and the results were outstanding. Highly recommend!', 2),
('Jennifer L.', 'Santa Monica, CA', 'They did an incredible job on our vintage armchair. I was worried about the delicate fabric, but they knew exactly how to handle it. The chair looks better than when we bought it!', 3),
('Michael R.', 'Pasadena, CA', 'Quick, professional, and affordable. They cleaned our car interior and it smells and looks like new. Will definitely be using their services again. Five stars!', 4);

-- Site content (hero section)
INSERT INTO site_content (section, content_key, content_value, content_type) VALUES
('hero', 'title', 'Professional Furniture and Carpet Dry Cleaning', 'text'),
('hero', 'subtitle', 'Expert dry cleaning for furniture and carpets in Los Angeles. We bring new life to your favorite pieces with eco-friendly solutions.', 'text'),
('hero', 'cta_text', 'Get Free Estimate', 'text'),
('hero', 'background_image', '/img/home/hero_placeholder.jpg', 'image_url');

-- Site content (about section)
INSERT INTO site_content (section, content_key, content_value, content_type) VALUES
('about', 'title', 'About Silk & Shine Studio', 'text'),
('about', 'description', 'With years of experience in professional furniture and carpet cleaning, we deliver outstanding results using eco-friendly products and advanced techniques.', 'text'),
('about', 'image', '/img/home/placeholder_about.jpg', 'image_url');

-- Site content (contact info)
INSERT INTO site_content (section, content_key, content_value, content_type) VALUES
('contact_info', 'phone', '+1 (323) 555-0178', 'text'),
('contact_info', 'email', 'info@silkandshine.com', 'text'),
('contact_info', 'address', 'Los Angeles, California', 'text'),
('contact_info', 'hours', 'Mon-Sat: 8AM - 7PM', 'text');

-- Site content (footer)
INSERT INTO site_content (section, content_key, content_value, content_type) VALUES
('footer', 'copyright_text', '2026 Silk & Shine Studio. All Rights Reserved.', 'text'),
('footer', 'facebook_url', '#', 'text'),
('footer', 'instagram_url', '#', 'text'),
('footer', 'twitter_url', '#', 'text'),
('footer', 'youtube_url', '#', 'text');
