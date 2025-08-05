# FlyAway API Testing with Postman

This project contains comprehensive API testing for the FlyAway Airline Booking System using Postman and Newman.

## Project Structure

```
postman-testing/
├── FlyAway_API_Tests.postman_collection.json    # Postman collection
├── FlyAway_Environment.postman_environment.json  # Environment variables
├── run-tests.sh                                  # Linux/Mac execution script
├── run-tests.bat                                 # Windows execution script
├── reports/                                      # Test reports directory
└── README.md                                     # This file
```

## Prerequisites

- Node.js and npm installed
- FlyAway application running on `http://localhost:8080/FlyAway/`
- Postman (for manual testing)
- Newman (for CLI testing)

## Installation

### 1. Install Newman
```bash
npm install -g newman
```

### 2. Install Newman HTML Reporter
```bash
npm install -g newman-reporter-html
```

## Test Collection Overview

### Flight API Tests
- **Get Flights - Valid Date (Monday)**: Tests successful flight retrieval for Monday
- **Get Flights - Valid Date (Friday)**: Tests successful flight retrieval for Friday
- **Get Flights - Missing Date Parameter**: Tests error handling for missing date
- **Get Flights - Invalid Date Format**: Tests error handling for invalid date format
- **Get Flights - Empty Date Parameter**: Tests error handling for empty date

### Booking API Tests
- **Get Booked Seats - Valid Flight ID**: Tests successful booking retrieval
- **Get Booked Seats - Another Flight ID**: Tests booking retrieval for different flight
- **Get Booked Seats - Missing Flight ID**: Tests error handling for missing flight ID
- **Get Booked Seats - Non-existent Flight ID**: Tests handling of non-existent flight

### Performance Tests
- **Flight API Performance Test**: Tests response time and size for flight API
- **Booking API Performance Test**: Tests response time and size for booking API

## Running Tests

### Option 1: Using Postman Desktop App

1. **Import Collection**:
   - Open Postman
   - Click "Import" → "File" → Select `FlyAway_API_Tests.postman_collection.json`

2. **Set Environment**:
   - Import `FlyAway_Environment.postman_environment.json`
   - Select the environment from the dropdown

3. **Run Tests**:
   - Click "Runner" in the top menu
   - Select the collection
   - Click "Run FlyAway API Tests"

### Option 2: Using Newman CLI

#### Linux/Mac:
```bash
# Make script executable
chmod +x run-tests.sh

# Run tests
./run-tests.sh
```

#### Windows:
```cmd
# Run tests
run-tests.bat
```

#### Manual Newman Command:
```bash
newman run FlyAway_API_Tests.postman_collection.json \
    --environment FlyAway_Environment.postman_environment.json \
    --reporters cli,html \
    --reporter-html-export reports/api-test-report.html
```

## Test Coverage

### API Endpoints Tested

1. **GET /api/flights**
   - ✅ Valid date parameter
   - ✅ Missing date parameter
   - ✅ Invalid date format
   - ✅ Empty date parameter
   - ✅ Different days of the week

2. **GET /api/flights/{flightId}/booked-seats**
   - ✅ Valid flight ID
   - ✅ Missing flight ID
   - ✅ Non-existent flight ID
   - ✅ Multiple flight IDs

### Test Validations

#### Response Status Codes
- 200: Successful responses
- 400: Bad request errors
- 500: Server errors

#### Response Format
- JSON structure validation
- Required fields presence
- Data type validation
- Array structure validation

#### Performance Metrics
- Response time < 2000ms
- Response size < 10KB
- Acceptable performance < 1000ms

#### Business Logic
- Date to day conversion
- Flight availability by day
- Booking data integrity
- Error message accuracy

## Test Data

### Flight Test Data
- **Valid Dates**: 2024-07-01 (Monday), 2024-07-05 (Friday)
- **Invalid Dates**: "invalid-date", empty string
- **Flight IDs**: 1, 2, 999 (non-existent)

### Expected Responses
- **Success**: JSON with status, message, data, count
- **Error**: JSON with status, message, statusCode

## Environment Variables

```json
{
  "baseUrl": "http://localhost:8080/FlyAway"
}
```

## Test Reports

### HTML Reports
- Generated in `reports/` directory
- Timestamped filenames
- Detailed test results
- Performance metrics
- Error details

### CLI Reports
- Real-time test execution
- Pass/fail summary
- Response times
- Error messages

## Troubleshooting

### Common Issues

1. **Newman Not Found**
   ```bash
   npm install -g newman
   ```

2. **HTML Reporter Not Found**
   ```bash
   npm install -g newman-reporter-html
   ```

3. **Application Not Running**
   - Verify FlyAway is running on `http://localhost:8080/FlyAway/`
   - Check Tomcat logs for errors

4. **Database Connection Issues**
   - Ensure MySQL is running
   - Verify database credentials
   - Check if sample data is loaded

5. **Test Failures**
   - Check API documentation
   - Verify endpoint URLs
   - Review error messages in reports

### Debug Mode
```bash
newman run FlyAway_API_Tests.postman_collection.json \
    --environment FlyAway_Environment.postman_environment.json \
    --reporters cli \
    --verbose
```

## Integration with CI/CD

### Jenkins Integration
```groovy
pipeline {
    agent any
    stages {
        stage('API Tests') {
            steps {
                sh '''
                    npm install -g newman newman-reporter-html
                    newman run FlyAway_API_Tests.postman_collection.json \
                        --environment FlyAway_Environment.postman_environment.json \
                        --reporters cli,html \
                        --reporter-html-export reports/api-test-report.html
                '''
            }
            post {
                always {
                    publishHTML([
                        allowMissing: false,
                        alwaysLinkToLastBuild: true,
                        keepAll: true,
                        reportDir: 'reports',
                        reportFiles: 'api-test-report.html',
                        reportName: 'API Test Report'
                    ])
                }
            }
        }
    }
}
```

## Best Practices

1. **Test Organization**: Group related tests in folders
2. **Environment Variables**: Use variables for base URLs and credentials
3. **Test Scripts**: Write comprehensive test scripts for validation
4. **Error Handling**: Test both success and error scenarios
5. **Performance Testing**: Include response time and size validations
6. **Documentation**: Maintain clear test descriptions and comments

## Future Enhancements

1. **Data-Driven Testing**: Use CSV files for test data
2. **Authentication Testing**: Add tests for protected endpoints
3. **Load Testing**: Implement concurrent request testing
4. **API Contract Testing**: Validate against OpenAPI specifications
5. **Monitoring Integration**: Send test results to monitoring tools
6. **Custom Reporters**: Create custom Newman reporters

## Contributing

1. Follow the existing test structure
2. Add appropriate test cases for new endpoints
3. Ensure all tests pass before committing
4. Update documentation for new features
5. Maintain test data consistency

## Support

For questions or issues:
1. Check the troubleshooting section
2. Review test reports for error details
3. Verify application and database status
4. Refer to API documentation 