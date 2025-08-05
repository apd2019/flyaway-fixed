# FlyAway - Flight Booking System

A Java web application for booking international flight tickets, built with JSP, Servlets, and MySQL.

## Features

- Search flights by source, destination, date, and number of passengers
- View available flights with pricing
- Admin panel for flight management
- Responsive web interface
- Secure admin authentication

## Prerequisites

- Java 8 or higher
- Apache Tomcat 9
- MySQL 8.0 or higher
- Maven 3.6 or higher

## Setup Instructions

### 1. Database Setup

1. Install MySQL Server on your system
2. Create a new database and user:
   ```sql
   CREATE DATABASE flyaway;
   CREATE USER 'flyaway_user'@'localhost' IDENTIFIED BY 'your_password';
   GRANT ALL PRIVILEGES ON flyaway.* TO 'flyaway_user'@'localhost';
   FLUSH PRIVILEGES;
   ```

3. Import the database schema:
   ```bash
   mysql -u flyaway_user -p flyaway < flyaway_local.sql
   ```

### 2. Database Configuration

Update the database connection settings in `web/META-INF/context.xml`:

```xml
<Resource name="jdbc/flyaway" 
          auth="Container" 
          type="javax.sql.DataSource"
          maxTotal="20" 
          maxIdle="10" 
          maxWaitMillis="-1"
          username="flyaway_user" 
          password="your_password" 
          driverClassName="com.mysql.cj.jdbc.Driver"
          url="jdbc:mysql://localhost:3306/flyaway?useSSL=false&amp;serverTimezone=UTC"/>
```

### 3. Build the Project

1. Navigate to the project directory
2. Run Maven build:
   ```bash
   mvn clean package
   ```

### 4. Deploy to Tomcat

1. Copy the generated WAR file from `target/FlyAway.war` to `{TOMCAT_HOME}/webapps/`
2. Start Tomcat server:
   ```bash
   {TOMCAT_HOME}/bin/startup.sh  # Linux/Mac
   {TOMCAT_HOME}/bin/startup.bat # Windows
   ```

### 5. Access the Application

- **Main Application**: http://localhost:8080/FlyAway/
- **Admin Login**: http://localhost:8080/FlyAway/login.jsp

### 6. Admin Credentials

- **Email**: admin@flyaway.com
- **Password**: Admin

## Project Structure

```
FlyAway/
├── src/main/java/
│   ├── model/           # Data models
│   ├── servlets/        # Servlet classes
│   └── util/            # Utility classes
├── web/                 # Web resources
│   ├── WEB-INF/         # Configuration files
│   ├── img/             # Images
│   ├── style/           # CSS files
│   └── *.jsp            # JSP pages
├── pom.xml              # Maven configuration
└── flyaway_local.sql    # Database setup script
```

## Key Components

### Models
- `Search.java`: Handles flight search parameters
- `Booking.java`: Manages booking information

### Servlets
- `SearchServlet.java`: Processes flight search requests
- `Login.java`: Handles admin authentication
- `ChangePassword.java`: Manages password changes

### Database
- Uses MySQL with connection pooling via JNDI
- Fallback to direct JDBC connection if JNDI fails
- Proper resource management with try-with-resources

## Troubleshooting

### Common Issues

1. **Database Connection Error**
   - Verify MySQL is running
   - Check database credentials in `context.xml`
   - Ensure database and tables exist

2. **Tomcat Deployment Issues**
   - Check Tomcat logs in `{TOMCAT_HOME}/logs/`
   - Verify Java version compatibility
   - Ensure all dependencies are included in WAR

3. **404 Errors**
   - Verify WAR file is properly deployed
   - Check web.xml servlet mappings
   - Ensure context path is correct

### Logs Location
- Tomcat logs: `{TOMCAT_HOME}/logs/catalina.out`
- Application logs: Check Tomcat console output

## Development

### Adding New Features
1. Create new servlet classes in `src/main/java/servlets/`
2. Add servlet mappings in `web/WEB-INF/web.xml`
3. Create corresponding JSP pages in `web/`
4. Update database schema if needed

### Database Changes
1. Update `flyaway_local.sql` with new schema
2. Modify `DatabaseUtil.java` if connection parameters change
3. Test with local database before deployment

## Security Notes

- Change default admin credentials in production
- Use HTTPS in production environment
- Implement proper input validation
- Consider using connection encryption for database

## License

This project is part of the Simplilearn course materials.

## Support

For issues and questions, please check the troubleshooting section above or refer to the course documentation.
