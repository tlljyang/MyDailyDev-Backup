CREATE DATABASE uic_example;

USE uic_example;

CREATE TABLE programs(
    p_code VARCHAR(100) PRIMARY KEY,
    p_name VARCHAR(100) NOT NULL,
    division VARCHAR(100),
    director VARCHAR(100)
);

CREATE TABLE course(
    c_name VARCHAR(100) PRIMARY KEY,
    credits INT NOT NULL,
    domain VARCHAR(100),
    c_number VARCHAR(100)
);

CREATE TABLE instructors(
    id VARCHAR(100) PRIMARY KEY,
    i_name VARCHAR(100) NOT NULL,
    title VARCHAR(100),
    salary NUMERIC(10,2),
    program VARCHAR(100),
    FOREIGN KEY (program) REFERENCES programs(p_code)
);

CREATE TABLE students(
    id VARCHAR(100) PRIMARY KEY,
    s_name VARCHAR(100) NOT NULL,
    year INT,
    gpa FLOAT,
    major VARCHAR(100)
);

CREATE TABLE contact(
    id VARCHAR(100),
    phone VARCHAR(100),
    PRIMARY KEY (id, phone),
    FOREIGN KEY (id) REFERENCES students(id)
);

CREATE TABLE books(
    ISBN VARCHAR(100) PRIMARY KEY,
    b_title VARCHAR(100) NOT NULL,
    author VARCHAR(100)
);

CREATE TABLE section(
    c_name VARCHAR(100),
    s_number VARCHAR(100),
    sem VARCHAR(100),
    venue VARCHAR(100),
    time TIME,
    instructor_id VARCHAR(100),
    PRIMARY KEY (c_name, s_number, sem),
    FOREIGN KEY (c_name) REFERENCES course(c_name),
    FOREIGN KEY (instructor_id) REFERENCES instructors(id)
);

CREATE TABLE enroll(
    id VARCHAR(100),
    c_name VARCHAR(100),
    s_number VARCHAR(100),
    sem VARCHAR(100),
    grade VARCHAR(100),
    PRIMARY KEY (id, c_name, s_number, sem),
    FOREIGN KEY (id) REFERENCES students(id),
    FOREIGN KEY (c_name, s_number, sem) REFERENCES section(c_name, s_number, sem)
);

CREATE TABLE offer(
    p_code VARCHAR(100),
    c_name VARCHAR(100),
    PRIMARY KEY (p_code, c_name),
    FOREIGN KEY (p_code) REFERENCES programs(p_code),
    FOREIGN KEY (c_name) REFERENCES course(c_name)
);

CREATE TABLE borrow(
    id VARCHAR(100) NOT NULL,
    ISBN VARCHAR(100) NOT NULL,
    return_date DATE,
    borrow_date DATE NOT NULL,
    PRIMARY KEY (id, ISBN),
    FOREIGN KEY (id) REFERENCES students(id),
    FOREIGN KEY (ISBN) REFERENCES books(ISBN)
);