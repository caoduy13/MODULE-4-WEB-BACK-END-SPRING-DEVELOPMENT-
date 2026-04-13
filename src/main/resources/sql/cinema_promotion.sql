CREATE DATABASE IF NOT EXISTS cinema_promotion;
USE cinema_promotion;

CREATE TABLE IF NOT EXISTS promotions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    discount DECIMAL(15, 0) NOT NULL,
    detail TEXT NOT NULL
);

INSERT INTO promotions (title, start_date, end_date, discount, detail) VALUES
('Khuyen Mai Nam Moi', '2025-03-04', '2025-03-01', 5000, 'Giam gia chuong trinh'),
('Khuyen Mai Valentine', '2025-04-04', '2025-04-01', 50000, 'Tet den moi nguoi hay di xem phim di'),
('Khuyen Mai Sinh Nhat', '2025-04-16', '2025-04-23', 50000, 'Giam gia ve');
