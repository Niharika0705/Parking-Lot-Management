# Parking Lot Management System

A web-based application for efficient management of parking lots, built with Spring Boot and Thymeleaf.

## Table of Contents
- [Overview](#overview)
- [Features](#features)
- [Technologies Used](#technologies-used)
- [System Requirements](#system-requirements)
- [Installation](#installation)
- [Usage](#usage)
- [API Endpoints](#api-endpoints)
- [Database Schema](#database-schema)
- [Screenshots](#screenshots)


## Overview

The Parking Lot Management System is designed to streamline the process of managing parking facilities. It provides a user-friendly interface for parking attendants to monitor and control the parking slots, check-in and check-out vehicles, and generate parking tickets.

## Features

- **Parking Slot Management**:
  - View all parking slots
  - Add new parking slots with different types (Standard, Handicapped, Compact, Electric)
  - Delete unused parking slots
  - See real-time availability status

- **Vehicle Management**:
  - Check-in vehicles with license plate information
  - Assign vehicles to available parking slots
  - Check-out vehicles and free up parking slots

- **Ticket Management**:
  - Generate tickets automatically upon vehicle check-in
  - View all active and completed parking tickets
  - Track check-in and check-out times

## Technologies Used

- **Backend**: Java with Spring Boot 3.x
- **Frontend**: Thymeleaf, Bootstrap 5
- **Database**: MySQL
- **Build Tool**: Maven
- **Version Control**: Git

## System Requirements

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

## Installation

1. **Clone the repository**:
   ```bash
   git clone https://github.com/ulthimanju/Parking-Lot-Management.git
   cd Parking-Lot-Management
   ```

2. **Create MySQL Database**:
   ```sql
   CREATE DATABASE parking_db;
   ```

3. **Configure application.properties**:
   Update the database connection settings in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/parking_db
   spring.datasource.username=your_username (default: root)
   spring.datasource.password=your_password (using "#" comment this line if there is no password)
   ```

4. **Build the application**:
   ```bash
   mvn clean install
   ```

5. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

The application will be available at `http://localhost:8080`

## Usage

### Web Interface

1. **Home Page**: Navigate to `http://localhost:8080` to access the main dashboard.
2. **Parking Slots Management**: Go to `Parking Slots` section to view, add, or delete parking slots.
3. **Check-In Vehicle**: Use the `Check-In Vehicle` option to park a new vehicle.
4. **Ticket Management**: View all tickets and check-out vehicles in the `Tickets` section.

### API Usage

The system also provides a RESTful API for integration with other applications:

```bash
# Get all parking slots
curl -X GET http://localhost:8080/api/parking/slots

# Add a new parking slot
curl -X POST http://localhost:8080/api/parking/slots -H "Content-Type: application/json" -d '{"type":"Standard","occupied":false}'

# Check-in a vehicle
curl -X POST http://localhost:8080/api/parking/checkin?parkingSlotId=1 -H "Content-Type: application/json" -d '{"licensePlate":"ABC123","type":"Sedan"}'
```

## API Endpoints

| Method | URL                                | Description                       |
|--------|-----------------------------------|-----------------------------------|
| GET    | /api/parking/slots                | Get all parking slots             |
| POST   | /api/parking/slots                | Add a new parking slot            |
| DELETE | /api/parking/slots/{id}           | Delete a parking slot             |
| POST   | /api/parking/checkin              | Check-in a vehicle                |
| POST   | /api/parking/checkout/{ticketId}  | Check-out a vehicle               |
| GET    | /api/parking/tickets              | Get all tickets                   |

## Database Schema

The application uses the following database tables:

- **parking_slot**: Stores information about parking slots.
  - id (Primary Key)
  - type (String)
  - is_occupied (Boolean)

- **vehicle**: Stores information about vehicles.
  - id (Primary Key)
  - license_plate (String)
  - type (String)

- **ticket**: Stores information about parking tickets.
  - id (Primary Key)
  - check_in_time (DateTime)
  - check_out_time (DateTime)
  - vehicle_id (Foreign Key)
  - parking_slot_id (Foreign Key)

## Screenshots

![image](https://github.com/user-attachments/assets/b887203e-ac4c-4664-bb3c-2d43064d1e2b)
![image](https://github.com/user-attachments/assets/f1202787-8de2-4acc-b641-2d298e4f9ad6)
![image](https://github.com/user-attachments/assets/7b76143d-917c-4a05-b967-de32301b33fa)
![image](https://github.com/user-attachments/assets/760501dc-095b-4d7d-8651-8272ce1a9dae)

# this entire project is created or developped by copilot agent (Ai generated content)
