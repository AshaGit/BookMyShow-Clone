-- Cities
INSERT INTO cities (id, name, state) VALUES (1, 'Mumbai', 'Maharashtra');
INSERT INTO cities (id, name, state) VALUES (2, 'Bangalore', 'Karnataka');
INSERT INTO cities (id, name, state) VALUES (3, 'Delhi', 'Delhi');

-- Movies
INSERT INTO movies (id, title, description, duration_minutes, language, genre, release_date, rating)
VALUES (1, 'Inception', 'A mind-bending thriller', 148, 'ENGLISH', 'SCI_FI', '2024-01-15', 8.8);
INSERT INTO movies (id, title, description, duration_minutes, language, genre, release_date, rating)
VALUES (2, 'RRR', 'Epic action drama', 187, 'TELUGU', 'ACTION', '2024-02-20', 8.5);
INSERT INTO movies (id, title, description, duration_minutes, language, genre, release_date, rating)
VALUES (3, 'Jawan', 'Action thriller', 169, 'HINDI', 'THRILLER', '2024-03-10', 7.9);

-- Theatres
INSERT INTO theatres (id, name, address, city_id) VALUES (1, 'PVR Phoenix', 'Lower Parel, Mumbai', 1);
INSERT INTO theatres (id, name, address, city_id) VALUES (2, 'INOX Nariman Point', 'Nariman Point, Mumbai', 1);
INSERT INTO theatres (id, name, address, city_id) VALUES (3, 'PVR Forum Mall', 'Koramangala, Bangalore', 2);
INSERT INTO theatres (id, name, address, city_id) VALUES (4, 'INOX Garuda Mall', 'Magrath Road, Bangalore', 2);

-- Screens
INSERT INTO screens (id, name, total_seats, theatre_id) VALUES (1, 'Screen 1', 100, 1);
INSERT INTO screens (id, name, total_seats, theatre_id) VALUES (2, 'Screen 2', 80, 1);
INSERT INTO screens (id, name, total_seats, theatre_id) VALUES (3, 'Screen 1', 120, 2);
INSERT INTO screens (id, name, total_seats, theatre_id) VALUES (4, 'Screen 1', 100, 3);
INSERT INTO screens (id, name, total_seats, theatre_id) VALUES (5, 'Screen 1', 90, 4);

-- Seats for Screen 1 (PVR Phoenix) - 10 sample seats
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (1, 'A1', 'A', 1, 'REGULAR', 200.0, 1);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (2, 'A2', 'A', 2, 'REGULAR', 200.0, 1);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (3, 'A3', 'A', 3, 'REGULAR', 200.0, 1);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (4, 'B1', 'B', 1, 'PREMIUM', 350.0, 1);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (5, 'B2', 'B', 2, 'PREMIUM', 350.0, 1);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (6, 'B3', 'B', 3, 'PREMIUM', 350.0, 1);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (7, 'C1', 'C', 1, 'VIP', 500.0, 1);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (8, 'C2', 'C', 2, 'VIP', 500.0, 1);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (9, 'C3', 'C', 3, 'VIP', 500.0, 1);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (10, 'C4', 'C', 4, 'VIP', 500.0, 1);

-- Seats for Screen 1 (INOX Nariman Point) - 6 sample seats
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (11, 'A1', 'A', 1, 'REGULAR', 250.0, 3);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (12, 'A2', 'A', 2, 'REGULAR', 250.0, 3);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (13, 'B1', 'B', 1, 'PREMIUM', 400.0, 3);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (14, 'B2', 'B', 2, 'PREMIUM', 400.0, 3);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (15, 'C1', 'C', 1, 'VIP', 600.0, 3);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (16, 'C2', 'C', 2, 'VIP', 600.0, 3);

-- Seats for PVR Forum Mall Bangalore
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (17, 'A1', 'A', 1, 'REGULAR', 180.0, 4);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (18, 'A2', 'A', 2, 'REGULAR', 180.0, 4);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (19, 'B1', 'B', 1, 'PREMIUM', 300.0, 4);
INSERT INTO seats (id, seat_number, seat_row, column_number, seat_type, base_price, screen_id) VALUES (20, 'B2', 'B', 2, 'PREMIUM', 300.0, 4);

-- Shows (for today and tomorrow)
INSERT INTO shows (id, movie_id, screen_id, show_date, start_time, end_time) VALUES (1, 1, 1, CURRENT_DATE, '10:00:00', '12:30:00');
INSERT INTO shows (id, movie_id, screen_id, show_date, start_time, end_time) VALUES (2, 1, 1, CURRENT_DATE, '14:00:00', '16:30:00');
INSERT INTO shows (id, movie_id, screen_id, show_date, start_time, end_time) VALUES (3, 2, 3, CURRENT_DATE, '11:00:00', '14:00:00');
INSERT INTO shows (id, movie_id, screen_id, show_date, start_time, end_time) VALUES (4, 1, 3, CURRENT_DATE, '15:00:00', '17:30:00');
INSERT INTO shows (id, movie_id, screen_id, show_date, start_time, end_time) VALUES (5, 3, 4, CURRENT_DATE, '13:00:00', '16:00:00');
INSERT INTO shows (id, movie_id, screen_id, show_date, start_time, end_time) VALUES (6, 1, 4, CURRENT_DATE, '18:00:00', '20:30:00');

-- ShowSeats for Show 1 (Inception @ PVR Phoenix, 10:00 AM)
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (1, 1, 1, 'AVAILABLE', 200.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (2, 1, 2, 'AVAILABLE', 200.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (3, 1, 3, 'AVAILABLE', 200.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (4, 1, 4, 'AVAILABLE', 350.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (5, 1, 5, 'AVAILABLE', 350.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (6, 1, 6, 'AVAILABLE', 350.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (7, 1, 7, 'AVAILABLE', 500.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (8, 1, 8, 'AVAILABLE', 500.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (9, 1, 9, 'AVAILABLE', 500.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (10, 1, 10, 'AVAILABLE', 500.0, 0);

-- ShowSeats for Show 2 (Inception @ PVR Phoenix, 2:00 PM - afternoon show)
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (11, 2, 1, 'AVAILABLE', 200.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (12, 2, 2, 'AVAILABLE', 200.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (13, 2, 3, 'AVAILABLE', 200.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (14, 2, 4, 'AVAILABLE', 350.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (15, 2, 5, 'AVAILABLE', 350.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (16, 2, 6, 'AVAILABLE', 350.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (17, 2, 7, 'AVAILABLE', 500.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (18, 2, 8, 'AVAILABLE', 500.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (19, 2, 9, 'AVAILABLE', 500.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (20, 2, 10, 'AVAILABLE', 500.0, 0);

-- ShowSeats for Show 3 (RRR @ INOX Nariman Point, 11:00 AM)
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (21, 3, 11, 'AVAILABLE', 250.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (22, 3, 12, 'AVAILABLE', 250.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (23, 3, 13, 'AVAILABLE', 400.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (24, 3, 14, 'AVAILABLE', 400.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (25, 3, 15, 'AVAILABLE', 600.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (26, 3, 16, 'AVAILABLE', 600.0, 0);

-- ShowSeats for Show 4 (Inception @ INOX Nariman Point, 3:00 PM - afternoon show)
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (27, 4, 11, 'AVAILABLE', 250.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (28, 4, 12, 'AVAILABLE', 250.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (29, 4, 13, 'AVAILABLE', 400.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (30, 4, 14, 'AVAILABLE', 400.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (31, 4, 15, 'AVAILABLE', 600.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (32, 4, 16, 'AVAILABLE', 600.0, 0);

-- ShowSeats for Show 5 (Jawan @ PVR Forum Bangalore, 1:00 PM)
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (33, 5, 17, 'AVAILABLE', 180.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (34, 5, 18, 'AVAILABLE', 180.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (35, 5, 19, 'AVAILABLE', 300.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (36, 5, 20, 'AVAILABLE', 300.0, 0);

-- ShowSeats for Show 6 (Inception @ PVR Forum Bangalore, 6:00 PM)
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (37, 6, 17, 'AVAILABLE', 180.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (38, 6, 18, 'AVAILABLE', 180.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (39, 6, 19, 'AVAILABLE', 300.0, 0);
INSERT INTO show_seats (id, show_id, seat_id, status, price, version) VALUES (40, 6, 20, 'AVAILABLE', 300.0, 0);
