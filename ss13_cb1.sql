CREATE
DATABASE ss12_cb1;
USE
ss12_cb1;

CREATE TABLE Students
(
    student_id    INT PRIMARY KEY AUTO_INCREMENT,
    full_name     VARCHAR(100) NOT NULL,
    date_of_birth DATE         NOT NULL,
    email         VARCHAR(100) NOT NULL UNIQUE
);

-- Không có tham số, để lấy tất cả sinh viên trong bảng.
DELIMITER
$$
CREATE PROCEDURE get_all_students()
BEGIN
SELECT *
FROM Students;
end $$
DELIMITER ;

-- Thủ tục để thêm mới sinh viên vào bảng

DELIMITER
$$
CREATE PROCEDURE add_student(
    IN
        in_full_name VARCHAR (100),
    in_date_of_birth DATE,
    in_email VARCHAR (100)
)
BEGIN
INSERT INTO Students(full_name, date_of_birth, email)
    VALUE (in_full_name,in_date_of_birth,in_email);
end $$
DELIMITER ;

-- CALL add_student('NGUYEN KHANH TUNG', '2026-10-3','TUNGNGUYEN@GMAIL.COM');

-- Thủ tục để cập nhật lại thông tin sinh viên.

DELIMITER
$$
CREATE PROCEDURE update_student(
    IN
        in_id INT,
    in_full_name VARCHAR (100),
    in_date_of_birth DATE,
    in_email VARCHAR (100)
)
BEGIN
UPDATE Students
SET student_id    = in_id,
    full_name     = in_full_name,
    date_of_birth = in_date_of_birth,
    email         = in_email
WHERE student_id = in_id;
end $$
DELIMITER ;

-- CALL update_student (1,'NGUYEN VAN A','2020-12-12','TUNG@GMAIL.COM');

-- find_student_by_id:
-- Có một tham số đầu vào là in_id (INT) để lấy về sinh viên theo id truyền vào.

DELIMITER
$$
CREATE PROCEDURE find_student_by_id(
    IN in_id INT
)
BEGIN
SELECT *
FROM Students
WHERE student_id = in_id;
end $$
DELIMITER ;

-- CALL find_student_by_id(1);

-- delete_student:
-- Có một tham số đầu vào là in_id (INT) để xóa sinh viên theo id truyền vào.

DELIMITER
$$
CREATE PROCEDURE delete_student(
    IN in_id INT
)
BEGIN
DELETE
FROM Students
WHERE student_id = in_id;
end $$
DELIMITER ;

CALL delete_student (1);

-- tìm theo tên
DELIMITER
$$
CREATE PROCEDURE searchStudentByname(
    IN in_name VARCHAR(100)
)
BEGIN
SELECT *
FROM Students
WHERE full_name LIKE CONCAT('%', in_name , '%');
end $$
DELIMITER ;