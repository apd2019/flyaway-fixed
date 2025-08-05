# FlyAway Application Setup Guide

## Prerequisites
- Java 8 or higher
- Apache Tomcat 9.x
- MySQL 8.0 or higher
- Maven 3.6 or higher

## Step 1: Database Setup

1. **Start MySQL server**
2. **Create database and tables:**
   ```sql
   -- Run the SQL script
   mysql -u root -p < flyaway_local.sql
   ```
   
   Or manually:
   ```sql
   CREATE DATABASE flyaway;
   USE flyaway;
   -- Copy and paste contents of flyaway_local.sql
   ```

3. **Verify database setup:**
   ```sql
   USE flyaway;
   SHOW TABLES;
   SELECT * FROM flight;
   ```

## Step 2: Database Configuration

1. **Update database credentials** in `src/main/java/util/DatabaseUtil.java`:
   - Change `DB_USER` and `DB_PASSWORD` to match your MySQL setup
   - Default: username="root", password="password"

2. **Update context.xml** in `web/META-INF/context.xml`:
   - Change username and password to match your MySQL setup

## Step 3: Build and Deploy

1. **Build the project:**
   ```bash
   mvn clean package
   ```

2. **Deploy to Tomcat:**
   - Copy `target/FlyAway.war` to `{TOMCAT_HOME}/webapps/`
   - Or deploy directly from IDE

3. **Start Tomcat server**

## Step 4: Access Application

1. **Open browser and navigate to:**
   ```
   http://localhost:8080/FlyAway/
   ```

2. **Test the application:**
   - Search for flights (India to USA, Monday)
   - Complete booking process
   - Verify booking is saved in database

## Step 5: Verify Functionality

1. **Flight Search:**
   - Go to homepage
   - Click "Book Flights"
   - Enter travel details
   - Search for flights

2. **Booking Process:**
   - Select a flight
   - Enter passenger details
   - Complete payment
   - View booking confirmation

3. **Database Verification:**
   ```sql
   SELECT * FROM booking;
   ```

## Troubleshooting

### Common Issues:

1. **Database Connection Error:**
   - Verify MySQL is running
   - Check credentials in DatabaseUtil.java
   - Ensure flyaway database exists

2. **404 Errors:**
   - Verify Tomcat is running
   - Check application context path
   - Ensure WAR file is properly deployed

3. **No Flights Found:**
   - Verify flight data is loaded
   - Check date format (YYYY-MM-DD)
   - Ensure source/destination match database

### Logs:
- Check Tomcat logs: `{TOMCAT_HOME}/logs/catalina.out`
- Check application logs in IDE console

## Application Flow

1. **Homepage** (`index.jsp`) → Search Portal
2. **Search Portal** (`search-portal.jsp`) → Search Results
3. **Search Results** (`search-results.jsp`) → Booking Details
4. **Booking Details** (`booking-details.jsp`) → Payment
5. **Payment** (`payment.jsp`) → Thank You
6. **Thank You** (`thank-you.jsp`) → Confirmation

## Admin Features

- **Admin Login:** `/login.jsp`
- **Admin Dashboard:** `/admin-dashboard.jsp`
- **Add Flights:** `/add-flight.jsp`
- **View Bookings:** `/show-bookings.jsp` 