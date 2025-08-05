# FlyAway Automation Testing Project

This project contains comprehensive automation tests for the FlyAway Airline Booking System using Selenium WebDriver, TestNG, and Page Object Model (POM) design pattern.

## Project Structure

```
automation-testing/
├── src/
│   ├── main/java/
│   │   └── pages/           # Page Object Model classes
│   │       ├── BasePage.java
│   │       ├── HomePage.java
│   │       ├── SearchPortalPage.java
│   │       ├── SearchResultsPage.java
│   │       ├── BookingDetailsPage.java
│   │       ├── PaymentPage.java
│   │       ├── ThankYouPage.java
│   │       ├── LoginPage.java
│   │       ├── AdminDashboardPage.java
│   │       ├── AddFlightPage.java
│   │       ├── ShowBookingsPage.java
│   │       └── ChangePasswordPage.java
│   └── test/java/
│       └── tests/           # Test classes
│           ├── BaseTest.java
│           ├── HomePageTest.java
│           ├── FlightSearchTest.java
│           ├── FlightBookingTest.java
│           └── AdminTest.java
├── pom.xml                  # Maven configuration
├── testng.xml              # TestNG configuration
└── README.md               # This file
```

## Prerequisites

- Java 8 or higher
- Maven 3.6 or higher
- Chrome browser
- FlyAway application running on `http://localhost:8080/FlyAway/`

## Setup Instructions

### 1. Clone the Repository
```bash
git clone <repository-url>
cd automation-testing
```

### 2. Install Dependencies
```bash
mvn clean install
```

### 3. Start FlyAway Application
Make sure the FlyAway application is running on `http://localhost:8080/FlyAway/`

### 4. Run Tests
```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=HomePageTest

# Run with TestNG XML
mvn test -DsuiteXmlFile=testng.xml
```

## Test Coverage

### 1. Home Page Tests (`HomePageTest.java`)
- ✅ Verify homepage loads correctly
- ✅ Verify FlyAway logo is displayed
- ✅ Verify page title and subtitle
- ✅ Test navigation to search portal
- ✅ Test navigation to admin login

### 2. Flight Search Tests (`FlightSearchTest.java`)
- ✅ Verify search portal page loads
- ✅ Test valid flight search scenarios
- ✅ Test invalid flight search scenarios
- ✅ Test individual form field functionality
- ✅ Verify search results display

### 3. Flight Booking Tests (`FlightBookingTest.java`)
- ✅ Complete end-to-end booking flow
- ✅ Test booking details form validation
- ✅ Test payment form validation
- ✅ Test booking confirmation page
- ✅ Verify booking confirmation elements

### 4. Admin Tests (`AdminTest.java`)
- ✅ Test admin login page loads
- ✅ Test admin login form fields
- ✅ Test admin dashboard navigation
- ✅ Test add flight page navigation
- ✅ Test show bookings page navigation
- ✅ Test change password page navigation

## Page Object Model (POM)

The project uses the Page Object Model design pattern for better maintainability and reusability:

### BasePage
- Common WebDriver functionality
- Wait methods (explicit/implicit waits)
- Screenshot capture on failure
- Common utility methods

### Page Classes
Each page of the application has its corresponding page class:
- **HomePage**: Homepage elements and actions
- **SearchPortalPage**: Flight search form
- **SearchResultsPage**: Flight search results
- **BookingDetailsPage**: Passenger details form
- **PaymentPage**: Payment form
- **ThankYouPage**: Booking confirmation
- **LoginPage**: Admin login
- **AdminDashboardPage**: Admin dashboard
- **AddFlightPage**: Add flight form
- **ShowBookingsPage**: View bookings
- **ChangePasswordPage**: Change password form

## Test Data

The tests use the following test data:

### Valid Flight Search Data
- Date: "2024-07-01"
- Sources: India, USA, UK
- Destinations: India, USA, UK
- Persons: 1, 2, 3

### Booking Data
- Passenger names: "John Doe", "Jane Smith"
- Emails: "john.doe@email.com", "jane.smith@email.com"
- Phones: "1234567890", "9876543210"
- Card details: "1234567890123456", "9876543210987654"

## Test Execution

### Running Individual Tests
```bash
# Run specific test method
mvn test -Dtest=HomePageTest#testHomePageLoads

# Run specific test class
mvn test -Dtest=HomePageTest
```

### Running Test Suites
```bash
# Run all tests
mvn test

# Run with specific TestNG XML
mvn test -DsuiteXmlFile=testng.xml
```

### Parallel Execution
The TestNG configuration supports parallel execution:
- Parallel methods with thread-count=1 (can be increased)
- Sequential test execution for stability

## Test Reports

After test execution, TestNG generates HTML reports in the `target/surefire-reports` directory:
- `index.html`: Main test report
- `emailable-report.html`: Email-friendly report
- `testng-results.xml`: XML format report

## Screenshots

Screenshots are automatically captured on test failures and saved in the `screenshots` directory with timestamps.

## Configuration

### Browser Configuration
- Default: Chrome browser
- Headless mode can be enabled by modifying `BaseTest.java`
- Browser options can be customized in `setUp()` method

### URL Configuration
- Base URL: `http://localhost:8080/FlyAway/`
- Can be modified in `BaseTest.java`

### Timeout Configuration
- Implicit wait: 10 seconds
- Page load timeout: 30 seconds
- Explicit wait: 10 seconds

## Troubleshooting

### Common Issues

1. **WebDriver Issues**
   - Ensure Chrome browser is installed
   - WebDriverManager will automatically download compatible driver

2. **Application Not Running**
   - Verify FlyAway application is running on correct port
   - Check application logs for errors

3. **Test Failures**
   - Check screenshots in `screenshots` directory
   - Review TestNG reports for detailed error information
   - Verify test data matches application state

4. **Database Issues**
   - Ensure MySQL is running
   - Verify database connection in FlyAway application
   - Check if sample flight data is loaded

### Debug Mode
To run tests in debug mode:
```bash
mvn test -Dmaven.surefire.debug
```

## Best Practices

1. **Page Object Model**: All page interactions are encapsulated in page classes
2. **Explicit Waits**: Used for better reliability
3. **Data Providers**: Used for parameterized tests
4. **Screenshot Capture**: Automatic on test failures
5. **Logging**: Comprehensive logging for debugging
6. **Test Organization**: Tests organized by functionality

## Future Enhancements

1. **API Testing**: Integration with REST API tests
2. **Database Testing**: Direct database verification
3. **Cross-browser Testing**: Support for Firefox, Safari
4. **Mobile Testing**: Responsive design testing
5. **Performance Testing**: Load testing integration
6. **CI/CD Integration**: Jenkins pipeline integration

## Contributing

1. Follow the existing code structure
2. Add appropriate comments and documentation
3. Ensure all tests pass before committing
4. Update this README for any new features

## Contact

For questions or issues, please refer to the main project documentation or create an issue in the repository. 