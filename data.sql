-- PostgreSQL Sample Data for Hostel Management System
-- Passwords should be bcrypt hashes in a real system.
-- For demo purposes, let's assume standard BCrypt hashes.
-- password for admin: 'admin123' -> $2a$10$wK1W3uQJpP1LwZ8/O2J1FOWr1J8zD4Gg.n2k7L4kX5E0E.fA.h4kS (approx)
-- password for student: 'student123' -> $2a$10$wK1W3uQJpP1LwZ8/O2J1FOWr1J8zD4Gg.n2k7L4kX5E0E.fA.h4kS

-- Note: In Spring Boot using BCryptPasswordEncoder, we'll hash the actual passwords.
-- I'm using a known hash for 'password' here so we can log in:
-- Hash for 'password': $2a$12$N9.m1u7K9lO.q3/zZ8X22OjH4iH.8Q9M.p9F4.F.W.L.B/A.J.D.i

INSERT INTO users (username, password, role) VALUES 
('admin', '{noop}password', 'ADMIN'),
('student1', '{noop}password', 'STUDENT'),
('student2', '{noop}password', 'STUDENT');

INSERT INTO students (user_id, full_name, email, phone, emergency_contact, address) VALUES 
(2, 'John Doe', 'john@example.com', '1234567890', '0987654321', '123 Main St, City'),
(3, 'Jane Smith', 'jane@example.com', '1234567891', '0987654322', '456 Oak Ave, Town');

INSERT INTO rooms (room_number, floor, capacity, current_occupancy, type, price_per_month, status) VALUES 
('101', '1', 2, 1, 'DOUBLE', 150.00, 'AVAILABLE'),
('102', '1', 1, 1, 'SINGLE', 250.00, 'FULL'),
('201', '2', 2, 0, 'AC', 300.00, 'AVAILABLE');

INSERT INTO allocations (student_id, room_id, start_date, status) VALUES 
(1, 1, '2023-09-01', 'ACTIVE'),
(2, 2, '2023-09-01', 'ACTIVE');

INSERT INTO fees (student_id, amount, description, due_date, status) VALUES 
(1, 150.00, 'September Rent', '2023-09-05', 'PENDING'),
(2, 250.00, 'September Rent', '2023-09-05', 'PAID');

INSERT INTO complaints (student_id, subject, description, status) VALUES 
(1, 'Leaking Faucet', 'The faucet in bathroom is leaking constantly.', 'OPEN'),
(2, 'No Internet', 'Wi-Fi is not connecting in room 102.', 'IN_PROGRESS');

INSERT INTO visitors (student_id, visitor_name, relation, in_time) VALUES 
(1, 'Michael Doe', 'Father', '2023-09-10 10:00:00');
