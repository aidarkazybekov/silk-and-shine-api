CREATE TABLE site_contents (
    id BIGSERIAL PRIMARY KEY,
    section VARCHAR(50) NOT NULL,
    content_key VARCHAR(100) NOT NULL,
    content_value TEXT,
    value_type VARCHAR(20) NOT NULL DEFAULT 'text',
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    UNIQUE (section, content_key)
);

-- Hero Section
INSERT INTO site_contents (section, content_key, content_value, value_type) VALUES
    ('hero', 'title', 'Professional Furniture and Carpet Cleaning in Los Angeles', 'text'),
    ('hero', 'subtitle', 'Expert dry cleaning for furniture and carpets in LA. Fast, reliable, and eco-friendly.', 'text'),
    ('hero', 'cta_button_1', 'Get Started', 'text'),
    ('hero', 'cta_button_2', 'Our Services', 'text');

-- About Section
INSERT INTO site_contents (section, content_key, content_value, value_type) VALUES
    ('about', 'title', 'About Silk & Shine Studio', 'text'),
    ('about', 'paragraph_1', 'Based in Los Angeles, California, Silk & Shine Studio specializes in professional dry cleaning services for furniture and carpets. We bring years of expertise to every job, ensuring your home furnishings look and feel like new.', 'text'),
    ('about', 'paragraph_2', 'Our services include deep steam cleaning, sanitizing, and deodorizing. We use eco-friendly solutions that are safe for your family and pets while delivering exceptional results. Whether you need upholstery cleaning, carpet restoration, or mattress sanitization, we''re here to help.', 'text'),
    ('about', 'feature_1_title', 'Eco-Friendly Solutions', 'text'),
    ('about', 'feature_1_desc', 'Safe for families and pets', 'text'),
    ('about', 'feature_2_title', 'Fast & Reliable', 'text'),
    ('about', 'feature_2_desc', 'Quick turnaround times', 'text'),
    ('about', 'feature_3_title', 'Expert Service', 'text'),
    ('about', 'feature_3_desc', 'Professional cleaning technicians', 'text');

-- About Page
INSERT INTO site_contents (section, content_key, content_value, value_type) VALUES
    ('about_page', 'hero_title', 'About Us', 'text'),
    ('about_page', 'hero_subtitle', 'Learn more about Silk & Shine Studio and our commitment to excellence', 'text'),
    ('about_page', 'cta_title', 'Ready to Get Started?', 'text'),
    ('about_page', 'cta_text', 'Contact us today to schedule your professional cleaning service.', 'text'),
    ('about_page', 'cta_button', 'Book a Service', 'text');

-- Services Section
INSERT INTO site_contents (section, content_key, content_value, value_type) VALUES
    ('services', 'title', 'Our Services', 'text'),
    ('services', 'subtitle', 'Professional cleaning services with transparent pricing', 'text'),
    ('services', 'note_1_title', 'Optional Fast Drying', 'text'),
    ('services', 'note_1_text', 'Add 30% extra for same-day use (usable in 1-3 hours vs. 15-24 hours standard)', 'text'),
    ('services', 'note_2_title', 'Odor Removal', 'text'),
    ('services', 'note_2_text', 'Additional charge available for pet or human urine odor removal', 'text'),
    ('services', 'note_3_title', 'Payment Options', 'text'),
    ('services', 'note_3_text', 'Cash/Zelle: No fee | Cards/Venmo: +5% fee', 'text');

-- Services Page
INSERT INTO site_contents (section, content_key, content_value, value_type) VALUES
    ('services_page', 'hero_title', 'Our Services', 'text'),
    ('services_page', 'hero_subtitle', 'Professional cleaning services with transparent pricing', 'text'),
    ('services_page', 'furniture_desc_1', 'Our professional furniture cleaning service covers chairs, armchairs, couches, and loveseats of all sizes. We use deep steam cleaning technology that penetrates fabrics to remove dirt, stains, and allergens.', 'text'),
    ('services_page', 'furniture_desc_2', 'Whether it''s a regular couch, L-shaped, or U-shaped sectional — we handle it all with care and precision.', 'text'),
    ('services_page', 'carpet_desc_1', 'Restore your carpets and rugs to their original beauty with our professional cleaning service. We treat all types of fibers and materials, removing deep-set stains and odors.', 'text'),
    ('services_page', 'carpet_desc_2', 'Our eco-friendly solutions are safe for your family and pets while delivering exceptional results every time.', 'text'),
    ('services_page', 'mattress_desc_1', 'A clean mattress is essential for healthy sleep. Our sanitization service removes dust mites, bacteria, stains, and odors from your mattress.', 'text'),
    ('services_page', 'mattress_desc_2', 'We use professional-grade equipment and safe cleaning agents to ensure your sleeping surface is fresh and hygienic.', 'text'),
    ('services_page', 'cta_title', 'Need a Custom Quote?', 'text'),
    ('services_page', 'cta_text', 'Every space is unique. Contact us for a personalized estimate for your cleaning needs.', 'text'),
    ('services_page', 'cta_button', 'Get a Free Quote', 'text');

-- Testimonials Section
INSERT INTO site_contents (section, content_key, content_value, value_type) VALUES
    ('testimonials', 'title', 'What Our Clients Say', 'text'),
    ('testimonials', 'subtitle', 'Trusted by homeowners across Los Angeles', 'text');

-- Contact Section
INSERT INTO site_contents (section, content_key, content_value, value_type) VALUES
    ('contact', 'section_title', 'Get In Touch', 'text'),
    ('contact', 'section_desc', 'Ready to book a service? Fill out the form or contact us directly. We''re here to help make your furniture and carpets look their best.', 'text'),
    ('contact', 'phone', '+1 (424) 404-9747', 'text'),
    ('contact', 'email', 'info@silkandshine.com', 'text'),
    ('contact', 'location', 'Los Angeles, California', 'text'),
    ('contact', 'facebook_url', '#', 'text'),
    ('contact', 'instagram_url', '#', 'text'),
    ('contact', 'twitter_url', '#', 'text');

-- Contact Page
INSERT INTO site_contents (section, content_key, content_value, value_type) VALUES
    ('contact_page', 'hero_title', 'Contact Us', 'text'),
    ('contact_page', 'hero_subtitle', 'We''d love to hear from you. Reach out anytime!', 'text'),
    ('contact_page', 'info_title', 'You can find us at', 'text'),
    ('contact_page', 'social_title', 'Follow Us', 'text'),
    ('contact_page', 'text_title', 'Let us get in touch', 'text'),
    ('contact_page', 'text_para_1', 'Ready to book a service or have a question? We''re here to help make your furniture and carpets look their best. Reach out to us by phone, email, or visit our location in Los Angeles.', 'text'),
    ('contact_page', 'text_para_2', 'We offer free estimates and flexible scheduling to accommodate your needs. Our team is available seven days a week to ensure your home gets the care it deserves.', 'text');

-- Footer
INSERT INTO site_contents (section, content_key, content_value, value_type) VALUES
    ('footer', 'brand_desc', 'Professional furniture and carpet cleaning services in Los Angeles, California.', 'text'),
    ('footer', 'copyright', '© {year} Silk & Shine Studio. All Rights Reserved.', 'text');

-- Meta
INSERT INTO site_contents (section, content_key, content_value, value_type) VALUES
    ('meta', 'site_title', 'Silk & Shine Studio — Professional Cleaning Services', 'text'),
    ('meta', 'meta_description', 'Professional furniture and carpet cleaning services in Los Angeles. Eco-friendly, fast, and reliable.', 'text');
