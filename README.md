# Shipment Management System - Spring Boot Application

## Project Overview
This is a professional Spring Boot application for managing shipments with REST API endpoints supporting POST and PUT operations using JPA and MySQL database.

## Project Structure
```
demoproject/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/klef/fsad/exam/
│   │   │       ├── ShipmentManagementApplication.java    (Main Spring Boot Class)
│   │   │       ├── model/
│   │   │       │   └── Shipment.java                     (Entity/Model Class)
│   │   │       ├── repository/
│   │   │       │   └── ShipmentRepository.java           (Repository Interface)
│   │   │       ├── service/
│   │   │       │   └── ShipmentService.java              (Business Logic Service)
│   │   │       └── controller/
│   │   │           └── ShipmentController.java           (REST Controller)
│   │   └── resources/
│   │       └── application.properties                    (Configuration File)
│   └── test/
│       └── java/com/klef/fsad/exam/                     (Test Directory)
└── pom.xml                                               (Maven Dependencies)
```

## Database Configuration
- **Database Name**: fsadexam
- **Host**: localhost
- **Port**: 3306
- **Username**: root
- **Password**: root

### Create Database
```sql
CREATE DATABASE IF NOT EXISTS fsadexam;
```

## Dependencies
- Spring Boot 2.7.14
- Spring Data JPA
- MySQL Connector
- Lombok
- Spring Web

## Building the Application

### Prerequisites
- Java 8 or higher
- Maven 3.6+
- MySQL Server running on localhost:3306

### Build Steps
1. Navigate to the project directory:
   ```bash
   cd demoproject
   ```

2. Clean and build the project:
   ```bash
   mvn clean install
   ```

3. Run the application:
   ```bash
   mvn spring-boot:run
   ```

   Or run the JAR file:
   ```bash
   java -jar target/shipment-management-1.0.0.jar
   ```

## API Endpoints

### 1. Add Shipment (POST) - Create a new shipment
**Endpoint**: `POST /api/shipments`

**Request Body**:
```json
{
  "shipmentId": "SHP001",
  "name": "Electronics Package",
  "date": "2024-03-15",
  "status": "PENDING",
  "quantity": 5,
  "origin": "New York",
  "destination": "Los Angeles",
  "carrier": "FedEx",
  "weight": 25.5,
  "specialInstructions": "Handle with care"
}
```

**Response**: HTTP 201 Created
```json
{
  "message": "Shipment created successfully",
  "status": "SUCCESS",
  "data": {
    "shipmentId": "SHP001",
    "name": "Electronics Package",
    "date": "2024-03-15",
    "status": "PENDING",
    "quantity": 5,
    "origin": "New York",
    "destination": "Los Angeles",
    "carrier": "FedEx",
    "weight": 25.5,
    "specialInstructions": "Handle with care",
    "createdAt": "2024-03-13"
  }
}
```

### 2. Update Shipment (PUT) - Update an existing shipment
**Endpoint**: `PUT /api/shipments/{shipmentId}`

**Example**: `PUT /api/shipments/SHP001`

**Request Body**:
```json
{
  "status": "IN_TRANSIT",
  "destination": "Chicago"
}
```

**Response**: HTTP 200 OK
```json
{
  "message": "Shipment updated successfully",
  "status": "SUCCESS",
  "data": {
    "shipmentId": "SHP001",
    "name": "Electronics Package",
    "date": "2024-03-15",
    "status": "IN_TRANSIT",
    "quantity": 5,
    "origin": "New York",
    "destination": "Chicago",
    "carrier": "FedEx",
    "weight": 25.5,
    "specialInstructions": "Handle with care",
    "createdAt": "2024-03-13"
  }
}
```

### 3. Get All Shipments (GET)
**Endpoint**: `GET /api/shipments`

**Response**: HTTP 200 OK

### 4. Get Shipment by ID (GET)
**Endpoint**: `GET /api/shipments/{shipmentId}`

**Example**: `GET /api/shipments/SHP001`

### 5. Get Shipments by Status (GET)
**Endpoint**: `GET /api/shipments/status/{status}`

**Example**: `GET /api/shipments/status/PENDING`

### 6. Get Shipments by Destination (GET)
**Endpoint**: `GET /api/shipments/destination/{destination}`

**Example**: `GET /api/shipments/destination/Los Angeles`

### 7. Delete Shipment (DELETE)
**Endpoint**: `DELETE /api/shipments/{shipmentId}`

**Example**: `DELETE /api/shipments/SHP001`

## Testing with Postman

### Step 1: Add a New Shipment (POST)
1. Open Postman
2. Create a new request with method POST
3. URL: `http://localhost:8080/api/shipments`
4. Set Headers:
   - `Content-Type: application/json`
5. Set Body (raw JSON):
   ```json
   {
     "shipmentId": "SHP001",
     "name": "Electronics Package",
     "date": "2024-03-15",
     "status": "PENDING",
     "quantity": 5,
     "origin": "New York",
     "destination": "Los Angeles",
     "carrier": "FedEx",
     "weight": 25.5,
     "specialInstructions": "Handle with care"
   }
   ```
6. Click Send

### Step 2: Update Shipment (PUT)
1. Create a new request with method PUT
2. URL: `http://localhost:8080/api/shipments/SHP001`
3. Set Headers:
   - `Content-Type: application/json`
4. Set Body (raw JSON):
   ```json
   {
     "status": "IN_TRANSIT",
     "destination": "Chicago"
   }
   ```
5. Click Send

### Step 3: Get All Shipments (GET)
1. Create a new request with method GET
2. URL: `http://localhost:8080/api/shipments`
3. Click Send

### Step 4: Get Specific Shipment
1. Create a new request with method GET
2. URL: `http://localhost:8080/api/shipments/SHP001`
3. Click Send

## Key Features
- ✅ Shipment ID is mandatory and must be provided at creation time
- ✅ Automatic timestamp tracking (createdAt)
- ✅ Comprehensive error handling and validation
- ✅ RESTful API design with proper HTTP status codes
- ✅ MySQL database with JPA/Hibernate ORM
- ✅ Service layer for business logic
- ✅ Repository pattern for data access
- ✅ Lombok for reducing boilerplate code
- ✅ CORS enabled for frontend integration
- ✅ Proper logging configuration

## Shipment Entity Fields
| Field | Type | Description |
|-------|------|-------------|
| shipmentId | String | Unique identifier (Mandatory, Cannot be null) |
| name | String | Shipment name/description |
| date | LocalDate | Shipment date |
| status | String | Shipment status (PENDING, IN_TRANSIT, DELIVERED, etc.) |
| quantity | Integer | Number of items |
| origin | String | Origin location |
| destination | String | Destination location |
| carrier | String | Carrier company name |
| weight | Double | Weight in kg |
| specialInstructions | String | Special handling instructions |
| createdAt | LocalDate | Auto-generated creation timestamp |

## Troubleshooting

### MySQL Connection Issues
- Ensure MySQL Server is running on localhost:3306
- Check username and password in application.properties
- Create the database using: `CREATE DATABASE IF NOT EXISTS fsadexam;`

### Port Already in Use
- Change server.port in application.properties to another port (e.g., 8081)

### Maven Build Issues
- Run `mvn clean` before building
- Check Java version: `java -version` (should be 1.8 or higher)

## Professional Implementation Notes
- Used Lombok to reduce boilerplate code
- Implemented proper exception handling
- Used transactional annotations for data consistency
- Followed Spring Boot best practices
- Organized code into Model-Repository-Service-Controller layers
- Implemented proper validation for Shipment ID
- Added comprehensive API documentation
- Used ResponseEntity for standardized API responses
