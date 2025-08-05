# FlyAway Unit Testing Project

This project contains comprehensive unit tests for the FlyAway Airline Booking System backend classes using TestNG and Mockito.

## Project Structure

```
unit-testing/
├── src/
│   ├── main/java/
│   │   ├── model/           # Model classes
│   │   │   ├── Search.java
│   │   │   └── Booking.java
│   │   └── util/            # Utility classes
│   │       └── DatabaseUtil.java
│   └── test/java/
│       └── tests/           # Unit test classes
│           ├── SearchTest.java
│           ├── BookingTest.java
│           └── DatabaseUtilTest.java
├── pom.xml                  # Maven configuration
├── testng.xml              # TestNG configuration
└── README.md               # This file
```

## Prerequisites

- Java 8 or higher
- Maven 3.6 or higher
- MySQL 8.0 or higher (for database tests)
- FlyAway database setup

## Setup Instructions

### 1. Database Setup
Ensure the FlyAway database is set up and running:
```sql
-- Run the SQL script from the main project
mysql -u root -p < ../flyaway_local.sql
```

### 2. Install Dependencies
```bash
mvn clean install
```

### 3. Run Tests
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=SearchTest

# Run with TestNG XML
mvn test -DsuiteXmlFile=testng.xml

# Run with coverage report
mvn clean test jacoco:report
```

## Test Coverage

### 1. Search Model Tests (`SearchTest.java`)
- ✅ Test getQuery method with valid data
- ✅ Test getQuery method with null values
- ✅ Test getQuery method with empty strings
- ✅ Test getQuery method with special characters
- ✅ Test getQuery method with different day formats
- ✅ Test static variable assignments
- ✅ Test query contains all required SQL components

### 2. Booking Model Tests (`BookingTest.java`)
- ✅ Test booking ID assignment
- ✅ Test flight name assignment
- ✅ Test passenger name assignment
- ✅ Test passenger email assignment
- ✅ Test passenger phone assignment
- ✅ Test ticket price assignment
- ✅ Test name on card assignment
- ✅ Test card details assignment
- ✅ Test complete booking data assignment
- ✅ Test null value assignments
- ✅ Test empty string assignments
- ✅ Test ticket price with zero value
- ✅ Test ticket price with negative value
- ✅ Test ticket price with large value

### 3. Database Utility Tests (`DatabaseUtilTest.java`)
- ✅ Test database connection creation
- ✅ Test database connection properties
- ✅ Test closeResources with null values
- ✅ Test closeResources with valid resources
- ✅ Test multiple connection creation
- ✅ Test connection after closing
- ✅ Test database URL format
- ✅ Test database driver loading
- ✅ Test database version
- ✅ Test connection timeout

## Test Execution

### Running Individual Tests
```bash
# Run specific test method
mvn test -Dtest=SearchTest#testGetQueryWithValidData

# Run specific test class
mvn test -Dtest=SearchTest
```

### Running Test Suites
```bash
# Run all tests
mvn test

# Run with specific TestNG XML
mvn test -DsuiteXmlFile=testng.xml
```

### Code Coverage
```bash
# Generate coverage report
mvn clean test jacoco:report

# View coverage report
# Open target/site/jacoco/index.html in browser
```

## Test Reports

After test execution, TestNG generates HTML reports in the `target/surefire-reports` directory:
- `index.html`: Main test report
- `emailable-report.html`: Email-friendly report
- `testng-results.xml`: XML format report

## Code Coverage Reports

JaCoCo generates coverage reports in the `target/site/jacoco` directory:
- `index.html`: Main coverage report
- Coverage metrics for each class and method

## Test Data

### Search Test Data
- Valid dates: "2024-07-01"
- Sources: "India", "USA", "UK", "New York"
- Destinations: "USA", "India", "UK", "Los Angeles"
- Days: "MONDAY", "TUESDAY", "FRIDAY", "MONDAY, TUESDAY"
- Persons: 1, 2, 3, 4

### Booking Test Data
- Flight IDs: "FL001"
- Flight names: "AIR India"
- Passenger names: "John Doe", "Jane Smith"
- Emails: "john.doe@email.com", "jane.smith@email.com"
- Phones: "1234567890", "9876543210"
- Ticket prices: 0, 43000, -100, 999999
- Card details: "1234567890123456", "9876543210987654"

## Configuration

### Database Configuration
- Database URL: `jdbc:mysql://localhost:3306/flyaway`
- Username: `root`
- Password: `password`
- Driver: `com.mysql.cj.jdbc.Driver`

### Test Configuration
- Parallel execution: Methods with thread-count=1
- Test timeout: Default TestNG timeout
- Coverage threshold: JaCoCo default settings

## Troubleshooting

### Common Issues

1. **Database Connection Errors**
   - Verify MySQL is running
   - Check database credentials
   - Ensure flyaway database exists
   - Verify network connectivity

2. **Test Failures**
   - Check TestNG reports for detailed error information
   - Verify test data matches database state
   - Ensure all dependencies are resolved

3. **Coverage Report Issues**
   - Run `mvn clean` before generating coverage
   - Check JaCoCo plugin configuration
   - Verify test execution completed successfully

### Debug Mode
To run tests in debug mode:
```bash
mvn test -Dmaven.surefire.debug
```

## Best Practices

1. **Test Organization**: Tests organized by class and functionality
2. **Test Data**: Comprehensive test data covering edge cases
3. **Assertions**: Clear and descriptive assertions
4. **Setup/Teardown**: Proper test isolation with @BeforeMethod
5. **Coverage**: High code coverage with meaningful tests
6. **Documentation**: Clear test descriptions and comments

## Future Enhancements

1. **Mock Testing**: Use Mockito for database operations
2. **Integration Tests**: End-to-end database testing
3. **Performance Tests**: Database performance testing
4. **Security Tests**: SQL injection and security testing
5. **Data Validation**: Input validation testing
6. **Error Handling**: Exception handling testing

## Contributing

1. Follow the existing test structure
2. Add appropriate test cases for new functionality
3. Ensure all tests pass before committing
4. Maintain high code coverage
5. Update this README for any new features

## Contact

For questions or issues, please refer to the main project documentation or create an issue in the repository. 