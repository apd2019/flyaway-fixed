# FlyAway - Quick Setup Guide

## ✅ Project Status: READY FOR DEPLOYMENT

The FlyAway project has been successfully fixed and is ready to run on Apache Tomcat 9.

## 🚀 Quick Start (5 minutes)

### 1. Prerequisites Check
- [ ] Java 8+ installed
- [ ] Apache Tomcat 9 installed
- [ ] MySQL 8.0+ installed
- [ ] Maven 3.6+ installed

### 2. Database Setup
```sql
-- Run these commands in MySQL
CREATE DATABASE flyaway;
CREATE USER 'flyaway_user'@'localhost' IDENTIFIED BY 'your_password';
GRANT ALL PRIVILEGES ON flyaway.* TO 'flyaway_user'@'localhost';
FLUSH PRIVILEGES;

-- Import the database schema
mysql -u flyaway_user -p flyaway < flyaway_local.sql
```

### 3. Update Database Configuration
Edit `web/META-INF/context.xml` and update the password:
```xml
password="your_password"  <!-- Change this to your MySQL password -->
```

### 4. Build & Deploy
```bash
# Windows
deploy.bat

# Linux/Mac
./deploy.sh
```

### 5. Deploy to Tomcat
1. Copy `target/FlyAway.war` to `{TOMCAT_HOME}/webapps/`
2. Start Tomcat: `{TOMCAT_HOME}/bin/startup.bat` (Windows) or `{TOMCAT_HOME}/bin/startup.sh` (Linux/Mac)
3. Access: http://localhost:8080/FlyAway/

## 🔧 What Was Fixed

### ✅ Maven Configuration
- Updated `pom.xml` with proper dependencies
- Added WAR packaging configuration
- Fixed Servlet API version for Tomcat 9

### ✅ Database Connection
- Created `DatabaseUtil.java` for proper connection management
- Added JNDI configuration in `context.xml`
- Fallback to direct JDBC connection
- Proper resource cleanup

### ✅ Code Updates
- Updated all JSP files to use new database utility
- Fixed deprecated MySQL driver usage
- Added proper error handling

### ✅ Documentation
- Comprehensive README with setup instructions
- Troubleshooting guide
- Deployment scripts for Windows and Linux

## 🎯 Admin Access
- **URL**: http://localhost:8080/FlyAway/login.jsp
- **Email**: admin@flyaway.com
- **Password**: Admin

## 🐛 Troubleshooting

### Build Issues
```bash
# Clean and rebuild
mvn clean package
```

### Database Connection Issues
1. Verify MySQL is running
2. Check credentials in `context.xml`
3. Ensure database exists: `mysql -u root -p -e "SHOW DATABASES;"`

### Tomcat Issues
1. Check logs: `{TOMCAT_HOME}/logs/catalina.out`
2. Verify Java version: `java -version`
3. Ensure WAR file is in `webapps/` directory

## 📁 Project Structure
```
FlyAway/
├── src/main/java/
│   ├── model/           # Data models
│   ├── servlets/        # Servlet classes
│   └── util/            # Database utility
├── web/                 # Web resources
├── target/              # Build output
├── pom.xml              # Maven config
├── flyaway_local.sql    # Database setup
└── README.md            # Full documentation
```

## 🎉 Success Indicators
- ✅ Maven build completes without errors
- ✅ WAR file generated in `target/` directory
- ✅ Application accessible at http://localhost:8080/FlyAway/
- ✅ Admin login works
- ✅ Flight search functionality works

## 📞 Support
If you encounter issues:
1. Check the troubleshooting section in README.md
2. Verify all prerequisites are installed
3. Check Tomcat logs for specific error messages

---
**Project Status**: ✅ Ready for Production Deployment 