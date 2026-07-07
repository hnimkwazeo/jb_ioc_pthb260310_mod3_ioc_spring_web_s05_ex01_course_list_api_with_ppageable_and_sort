CREATE DATABASE course_management_db;

-- 1. Chèn dữ liệu vào bảng instructors
INSERT INTO instructors (name, email) VALUES
                                          ('Nguyen Van A', 'vana@rikkei.com'),
                                          ('Tran Thi B', 'thib@rikkei.com');

-- 2. Chèn dữ liệu vào bảng students
INSERT INTO students (name, email) VALUES
                                       ('Le Van C', 'vanc@gmail.com'),
                                       ('Pham Thi D', 'thid@gmail.com');

-- 3. Chèn dữ liệu vào bảng courses (Giả sử instructor_id là 1 và 2)
INSERT INTO courses (title, status, instructor_id) VALUES
                                                       ('Java Programming', 'ACTIVE', 1),
                                                       ('ReactJS Fundamentals', 'COMPLETED', 2);

-- 4. Chèn dữ liệu vào bảng student_enrollments (Giả sử student_id 1,2 và course_id 1,2)
INSERT INTO student_enrollments (student_id, course_id) VALUES
                                                            (1, 3), -- Sinh viên C đăng ký khóa Java
                                                            (2, 4); -- Sinh viên D đăng ký khóa ReactJS

-- Truy vấn dữ liệu
SELECT * FROM courses;
SELECT * FROM instructors;
SELECT * FROM students;
SELECT * FROM student_enrollments;