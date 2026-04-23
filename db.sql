CREATE DATABASE online_exam;
USE online_exam;

CREATE TABLE users (
id INT AUTO_INCREMENT PRIMARY KEY,
username VARCHAR(50),
password VARCHAR(50)
);

CREATE TABLE questions (
id INT AUTO_INCREMENT PRIMARY KEY,
question VARCHAR(255),
option1 VARCHAR(100),
option2 VARCHAR(100),
option3 VARCHAR(100),
option4 VARCHAR(100),
correct_option INT
);

INSERT INTO users(username, password) VALUES ('admin', '1234');

INSERT INTO questions(question, option1, option2, option3, option4, correct_option)
VALUES
('Java is developed by?', 'Microsoft', 'Sun Microsystems', 'Google', 'Apple', 2),
('Which keyword is used for inheritance?', 'this', 'super', 'extends', 'implements', 3);