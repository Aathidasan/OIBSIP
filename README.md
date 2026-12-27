
# Online Reservation System

## Project Overview

The Online Reservation System is a Java desktop application developed as part of the Oasis Infobyte Java Development Internship.

The application allows users to log in, enter passenger details, book train reservations, and cancel existing bookings. It uses Java Swing for the graphical user interface and MySQL for storing user and reservation information.

## Features

- User login authentication
- Train number verification
- Automatic train name lookup
- Passenger reservation form
- PNR number generation
- Booking confirmation with reservation details
- Reservation cancellation using PNR
- Fetch reservation details before cancellation
- Input validation for passenger name and train number
- Journey date validation
- Prevents booking with empty fields
- Prevents source and destination from being the same
- MySQL database integration using JDBC

## Technologies Used

- Java
- Java Swing
- JDBC
- MySQL
- Eclipse IDE
- MySQL Connector/J

## Project Structure

```text
com.oibsip.reservation
|
|-- Main.java
|-- DBConnection.java
|-- LoginFrame.java
|-- ReservationFrame.java
|-- CancellationFrame.java
|-- DatabaseTest.java
```

## Database Setup

Create a database in MySQL:

```sql
CREATE DATABASE oibsip_reservation;
USE oibsip_reservation;
```

### Users Table

```sql
CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(100) NOT NULL
);
```

### Trains Table

```sql
CREATE TABLE trains (
    train_number VARCHAR(20) PRIMARY KEY,
    train_name VARCHAR(100) NOT NULL
);
```

### Reservations Table

```sql
CREATE TABLE reservations (
    pnr BIGINT PRIMARY KEY,
    passenger_name VARCHAR(100) NOT NULL,
    train_number VARCHAR(20) NOT NULL,
    train_name VARCHAR(100) NOT NULL,
    travel_class VARCHAR(30) NOT NULL,
    journey_date DATE NOT NULL,
    source VARCHAR(50) NOT NULL,
    destination VARCHAR(50) NOT NULL
);
```

### Sample Login Account

```sql
INSERT INTO users (username, password)
VALUES ('admin', 'admin123');
```

### Sample Train Records

```sql
INSERT INTO trains (train_number, train_name)
VALUES
('1213', 'Bharath Express'),
('12631', 'Nellai Express'),
('12632', 'Nellai Express'),
('12633', 'Kanyakumari Express'),
('12634', 'Kanyakumari Express');
```

Note: These are sample records created for project testing, not verified railway schedule information.

## How to Run the Project

1. Install Java JDK and Eclipse IDE.
2. Install MySQL and create the database and tables.
3. Add MySQL Connector/J to the Eclipse project build path.
4. Update the database connection details in `DBConnection.java`.
5. Run `DatabaseTest.java` to check the database connection.
6. Run `Main.java` to launch the application.
7. Log in using the sample account.

## Demo Login

Username: `admin`

Password: `admin123`

Note: This is a demo account. The project uses a simple password storage approach for educational purposes. A production application should use secure password hashing.

## Booking Process

1. Log in to the application.
2. Enter passenger details.
3. Enter a valid train number.
4. Retrieve the train name automatically.
5. Select the travel class and journey date.
6. Enter source and destination.
7. Click the Book Reservation button.
8. View the booking confirmation and generated PNR.

## Cancellation Process

1. Open the cancellation option.
2. Enter the PNR number.
3. View the reservation details.
4. Confirm the cancellation.
5. The reservation is removed from the database.

## Learning Outcomes

- Java Swing GUI development
- JDBC connectivity
- MySQL database operations
- SQL CRUD operations
- User authentication
- Input validation
- Exception handling
- Building a desktop application

## Author

Developed as part of the Oasis Infobyte Java Development Internship.
