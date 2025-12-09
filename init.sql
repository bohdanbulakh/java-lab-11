CREATE DATABASE IF NOT EXISTS company_db;
USE company_db;

CREATE TABLE IF NOT EXISTS departments (
                                           id INTEGER PRIMARY KEY AUTO_INCREMENT,
                                           name CHAR(30) NOT NULL,
    phone CHAR(15)
    );

CREATE TABLE IF NOT EXISTS employees (
                                         id INTEGER PRIMARY KEY AUTO_INCREMENT,
                                         surname VARCHAR(20) NOT NULL,
    name VARCHAR(10) NOT NULL,
    position VARCHAR(20),
    department_id INTEGER,
    FOREIGN KEY (department_id) REFERENCES departments(id)
    );

CREATE TABLE IF NOT EXISTS tasks (
                                     id INTEGER PRIMARY KEY AUTO_INCREMENT,
                                     description VARCHAR(50) NOT NULL,
    employee_id INTEGER,
    FOREIGN KEY (employee_id) REFERENCES employees(id) ON DELETE CASCADE
    );

INSERT INTO departments (name, phone) VALUES
                                          ('IT Department', '123-45-67'),
                                          ('HR Department', '987-65-43');

INSERT INTO employees (surname, name, position, department_id) VALUES
                                                                   ('Shevchenko', 'Taras', 'Developer', 1),
                                                                   ('Franko', 'Ivan', 'Manager', 2),
                                                                   ('Ukrainka', 'Lesya', 'Designer', 1);

INSERT INTO tasks (description, employee_id) VALUES
                                                 ('Fix database bug', 1),
                                                 ('Interview new candidates', 2),
                                                 ('Design main logo', 3);