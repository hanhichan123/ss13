CREATE DATABASE ss13_kha5;
USE ss13_kha5;

CREATE TABLE movies
(
    id       INT PRIMARY KEY AUTO_INCREMENT,
    title    VARCHAR(100),
    director VARCHAR(100),
    year     INT
);

-- Thêm Phim:

DELIMITER $$
CREATE PROCEDURE add_movie(
    IN
        in_title VARCHAR(100),
    in_director VARCHAR(100),
    in_year INT
)
BEGIN
INSERT INTO movies(title, director, year)
    VALUE (in_title, in_director, in_year);
end $$
DELIMITER ;

-- Liệt Kê Phim

DELIMITER $$
CREATE PROCEDURE list_movies()
BEGIN
SELECT * FROM movies;
end $$
DELIMITER ;

-- Sửa Phim:

DELIMITER $$
CREATE PROCEDURE update_movie(
    IN
        in_id INT,
    in_title VARCHAR(100),
    in_director VARCHAR(100),
    in_year INT
)
BEGIN
UPDATE movies
SET id       = in_id,
    title    = in_title,
    director = in_director,
    year     = in_year
WHERE id = in_id;
end $$
DELIMITER ;

-- Xóa Phim:

DELIMITER $$
CREATE PROCEDURE delete_movie(
    IN in_id INT
)
BEGIN
DELETE
FROM movies
WHERE id = in_id;
end $$
DELIMITER ;

CALL delete_movie(1);