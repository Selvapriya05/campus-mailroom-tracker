# Campus Mailroom Package Tracking System

A Spring Boot web application for managing incoming and outgoing parcels, tracking delivery status, and maintaining logs for accountability.

## Features

- **Package Management**: Log incoming and outgoing packages
- **User Management**: Handle students, staff, and mailroom staff
- **Status Tracking**: Track package delivery status with timestamps
- **Reporting**: Generate reports on delivery times and package volume
- **Audit Trail**: Maintain detailed logs for all package status changes

## Tech Stack

- **Backend**: Spring Boot (Spring Web, Spring Data JPA)
- **Database**: PostgreSQL
- **Frontend**: Thymeleaf (optional UI)
- **Build Tool**: Maven
- **Java Version**: 17

## Database Schema

### Users Table
- user_id (PK, AUTO_INCREMENT)
- name (VARCHAR(50))
- email (VARCHAR(100), UNIQUE)
- contact (VARCHAR(20))
- role (VARCHAR(20)) - Student/Staff/Admin/MailroomStaff
- join_date (TIMESTAMP)

### Packages Table
- package_id (PK, AUTO_INCREMENT)
- sender_id (FK to Users)
- receiver_id (FK to Users)
- description (VARCHAR(255))
- weight (DECIMAL(10,2))
- status (VARCHAR(20)) - Received/InTransit/Delivered/PickedUp
- received_at (TIMESTAMP)
- expected_delivery (TIMESTAMP)

### PackageLogs Table
- log_id (PK, AUTO_INCREMENT)
- package_id (FK to Packages)
- updated_by (FK to Users)
- status (VARCHAR(20))
- timestamp (TIMESTAMP)
- remarks (VARCHAR(255))

## API Endpoints

### User Management
- `POST /api/users` - Register new user
- `GET /api/users` - View all users

### Package Management
- `POST /api/packages` - Log new package
- `GET /api/packages` - View all packages
- `GET /api/packages/{id}` - View package details
- `GET /api/packages/user/{userId}` - View packages for a user
- `POST /api/packages/{id}/status` - Update package status
- `GET /api/packages/{id}/logs` - View logs for a package

### Reports
- `GET /api/reports/status-summary` - Report: count of packages by status

## Setup Instructions

1. **Prerequisites**
   - Java 17+
   - PostgreSQL
   - Maven

2. **Database Setup**
   ```sql
   CREATE DATABASE campus_mailroom;
   ```

3. **Configuration**
   - Update `src/main/resources/application.properties` with your database credentials

4. **Run Application**
   ```bash
   mvn spring-boot:run
   ```

5. **Access Application**
   - Web UI: http://localhost:8080
   - API Base URL: http://localhost:8080/api

## Usage Examples

### Register a User
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John Doe",
    "email": "john.doe@university.edu",
    "contact": "123-456-7890",
    "role": "Student"
  }'
```

### Log a New Package
```bash
curl -X POST http://localhost:8080/api/packages \
  -H "Content-Type: application/json" \
  -d '{
    "sender": {"userId": 1},
    "receiver": {"userId": 2},
    "description": "Books from Amazon",
    "weight": 2.5
  }'
```

### Update Package Status
```bash
curl -X POST "http://localhost:8080/api/packages/1/status?status=Delivered&updatedBy=1&remarks=Delivered to dorm room"
```

## Project Structure

```
src/main/java/com/campusmailroom/
├── PackageDeliveryApplication.java
├── controller/
│   ├── UserController.java
│   ├── PackageController.java
│   ├── ReportController.java
│   └── WebController.java
├── model/
│   ├── User.java
│   ├── Package.java
│   └── PackageLog.java
├── repository/
│   ├── UserRepository.java
│   ├── PackageRepository.java
│   └── PackageLogRepository.java
└── service/
    ├── UserService.java
    └── PackageService.java
```

## Future Enhancements

- Role-based authentication (Student/Staff/Admin/MailroomStaff)
- Email/SMS notifications when package status changes
- Visual dashboard for incoming vs outgoing packages
- Average delivery/pickup time SLA compliance tracking
- Barcode/QR code generation for packages
- Mobile app for package tracking