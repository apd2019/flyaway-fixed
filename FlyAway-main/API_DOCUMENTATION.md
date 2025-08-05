# FlyAway REST API Documentation

This document describes the REST API endpoints for the FlyAway Airline Booking System.

## Base URL
```
http://localhost:8080/FlyAway/api
```

## Authentication
Currently, the API does not require authentication. In a production environment, proper authentication and authorization should be implemented.

## Response Format
All API responses are returned in JSON format with the following structure:

### Success Response
```json
{
  "status": "success",
  "message": "Operation completed successfully",
  "data": [...],
  "count": 5
}
```

### Error Response
```json
{
  "status": "error",
  "message": "Error description",
  "statusCode": 400
}
```

## Endpoints

### 1. Get Flights by Date

**Endpoint:** `GET /api/flights`

**Description:** Retrieve all available flights for a specific date.

**Query Parameters:**
- `date` (required): Date in YYYY-MM-DD format

**Example Request:**
```
GET /api/flights?date=2024-07-01
```

**Example Response:**
```json
{
  "status": "success",
  "message": "Flights retrieved successfully",
  "data": [
    {
      "flight_id": "1",
      "name": "AIR India",
      "source": "India",
      "destination": "USA",
      "days": "MONDAY, TUESDAY, THURSDAY, SATURDAY",
      "ticket_price": "43000",
      "creation_time": "2022-05-14T04:49:17.124870"
    },
    {
      "flight_id": "2",
      "name": "USA Travel",
      "source": "USA",
      "destination": "India",
      "days": "MONDAY, TUESDAY, THURSDAY, SATURDAY, FRIDAY",
      "ticket_price": "32780",
      "creation_time": "2022-05-14T04:54:02.736294"
    }
  ],
  "count": 2
}
```

**Error Responses:**
- `400 Bad Request`: Date parameter is missing or invalid
- `500 Internal Server Error`: Database or server error

**Notes:**
- The API automatically converts the date to the day of the week and searches for flights that operate on that day
- Date format must be YYYY-MM-DD (e.g., 2024-07-01)
- Invalid date formats will return a 400 error

---

### 2. Get Booked Seats by Flight ID

**Endpoint:** `GET /api/flights/{flightId}/booked-seats`

**Description:** Retrieve all booked seats/passengers for a specific flight.

**Path Parameters:**
- `flightId` (required): The unique identifier of the flight

**Example Request:**
```
GET /api/flights/1/booked-seats
```

**Example Response:**
```json
{
  "status": "success",
  "message": "Booked seats retrieved successfully",
  "flight_id": "1",
  "data": [
    {
      "booking_id": "550e8400-e29b-41d4-a716-446655440000",
      "passenger_name": "John Doe",
      "passenger_email": "john.doe@email.com",
      "passenger_phone": "1234567890",
      "ticket_price": 43000.00,
      "booking_date": "2024-01-15T10:30:00.000000",
      "flight_name": "AIR India",
      "source": "India",
      "destination": "USA"
    },
    {
      "booking_id": "550e8400-e29b-41d4-a716-446655440001",
      "passenger_name": "Jane Smith",
      "passenger_email": "jane.smith@email.com",
      "passenger_phone": "9876543210",
      "ticket_price": 43000.00,
      "booking_date": "2024-01-15T11:45:00.000000",
      "flight_name": "AIR India",
      "source": "India",
      "destination": "USA"
    }
  ],
  "count": 2
}
```

**Error Responses:**
- `400 Bad Request`: Flight ID is missing or empty
- `500 Internal Server Error`: Database or server error

**Notes:**
- Returns all bookings for the specified flight
- Results are ordered by booking date (newest first)
- If no bookings exist for the flight, an empty array is returned
- The response includes flight details for context

---

## Usage Examples

### Using cURL

**Get flights for a specific date:**
```bash
curl -X GET "http://localhost:8080/FlyAway/api/flights?date=2024-07-01"
```

**Get booked seats for a flight:**
```bash
curl -X GET "http://localhost:8080/FlyAway/api/flights/1/booked-seats"
```

### Using JavaScript (Fetch API)

**Get flights for a specific date:**
```javascript
fetch('http://localhost:8080/FlyAway/api/flights?date=2024-07-01')
  .then(response => response.json())
  .then(data => {
    console.log('Flights:', data.data);
    console.log('Count:', data.count);
  })
  .catch(error => console.error('Error:', error));
```

**Get booked seats for a flight:**
```javascript
fetch('http://localhost:8080/FlyAway/api/flights/1/booked-seats')
  .then(response => response.json())
  .then(data => {
    console.log('Booked seats:', data.data);
    console.log('Count:', data.count);
  })
  .catch(error => console.error('Error:', error));
```

### Using Python (requests)

**Get flights for a specific date:**
```python
import requests

response = requests.get('http://localhost:8080/FlyAway/api/flights', 
                       params={'date': '2024-07-01'})
data = response.json()
print('Flights:', data['data'])
print('Count:', data['count'])
```

**Get booked seats for a flight:**
```python
import requests

response = requests.get('http://localhost:8080/FlyAway/api/flights/1/booked-seats')
data = response.json()
print('Booked seats:', data['data'])
print('Count:', data['count'])
```

## Error Handling

### Common Error Codes

- **400 Bad Request**: Invalid parameters or missing required fields
- **404 Not Found**: Resource not found (handled by servlet container)
- **500 Internal Server Error**: Server-side error or database connection issues

### Error Response Format
```json
{
  "status": "error",
  "message": "Detailed error description",
  "statusCode": 400
}
```

## Data Types

### Flight Object
```json
{
  "flight_id": "string",
  "name": "string",
  "source": "string",
  "destination": "string",
  "days": "string",
  "ticket_price": "string",
  "creation_time": "string (ISO 8601 format)"
}
```

### Booking Object
```json
{
  "booking_id": "string (UUID)",
  "passenger_name": "string",
  "passenger_email": "string",
  "passenger_phone": "string",
  "ticket_price": "number",
  "booking_date": "string (ISO 8601 format)",
  "flight_name": "string",
  "source": "string",
  "destination": "string"
}
```

## Rate Limiting

Currently, no rate limiting is implemented. In a production environment, consider implementing rate limiting to prevent abuse.

## CORS (Cross-Origin Resource Sharing)

The API currently does not implement CORS headers. For production use, configure appropriate CORS headers based on your requirements.

## Security Considerations

1. **Input Validation**: All inputs are validated on the server side
2. **SQL Injection Prevention**: Using PreparedStatements to prevent SQL injection
3. **Error Information**: Error messages are sanitized to prevent information leakage
4. **Authentication**: Implement proper authentication for production use

## Future Enhancements

1. **Authentication & Authorization**: JWT tokens or API keys
2. **Pagination**: For large datasets
3. **Filtering**: Additional query parameters for filtering results
4. **Sorting**: Order results by different fields
5. **Caching**: Implement response caching
6. **Rate Limiting**: Prevent API abuse
7. **Logging**: Comprehensive API usage logging
8. **Monitoring**: Health check endpoints

## Support

For API support or questions, please refer to the main project documentation or create an issue in the repository. 