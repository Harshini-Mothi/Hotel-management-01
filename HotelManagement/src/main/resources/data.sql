-- =========================
-- ADMIN USER
-- =========================
INSERT INTO users(user_id, full_name, email, username, password, role, status)
VALUES (
    'admin-001',
    'System Admin',
    'admin@hotel.com',
    'admin',
    'admin123',
    'ADMIN',
    'ACTIVE'
);

-- =========================
-- STAFF USER
-- =========================
INSERT INTO users(user_id, full_name, email, username, password, role, status)
VALUES (
    'staff-001',
    'Hotel Staff',
    'staff@hotel.com',
    'staff',
    'staff123',
    'STAFF',
    'ACTIVE'
);

-- =========================
-- ROOMS
-- =========================
INSERT INTO rooms(room_number, room_type, price, status)
VALUES
('101', 'STANDARD', 1500, 'AVAILABLE'),
('102', 'DELUXE', 2500, 'AVAILABLE'),
('201', 'SUITE', 4000, 'AVAILABLE');
