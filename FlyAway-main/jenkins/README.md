# Jenkins Automation Setup Guide

This guide explains how to set up and configure Jenkins for automating the FlyAway testing pipeline.

## Prerequisites

- Jenkins server (LTS version recommended)
- Java 8 or higher
- Git repository access
- MySQL database
- Node.js and npm
- Maven

## Jenkins Installation

### 1. Install Jenkins
```bash
# Ubuntu/Debian
wget -q -O - https://pkg.jenkins.io/debian-stable/jenkins.io.key | sudo apt-key add -
sudo sh -c 'echo deb https://pkg.jenkins.io/debian-stable binary/ > /etc/apt/sources.list.d/jenkins.list'
sudo apt-get update
sudo apt-get install jenkins

# Start Jenkins
sudo systemctl start jenkins
sudo systemctl enable jenkins
```

### 2. Initial Setup
1. Access Jenkins at `http://localhost:8080`
2. Get initial admin password: `sudo cat /var/lib/jenkins/secrets/initialAdminPassword`
3. Install suggested plugins
4. Create admin user

## Required Jenkins Plugins

Install these plugins via "Manage Jenkins" → "Manage Plugins":

### Core Plugins
- **Git plugin** - For Git integration
- **Pipeline** - For declarative pipelines
- **HTML Publisher** - For test reports
- **Email Extension** - For email notifications
- **Timestamper** - For build timestamps
- **AnsiColor** - For colored console output
- **Build Timeout** - For build timeout management

### Testing Plugins
- **JUnit** - For JUnit test results
- **TestNG Results** - For TestNG reports
- **Cobertura** - For code coverage
- **JaCoCo** - For Java coverage

### Additional Plugins
- **SonarQube Scanner** - For code quality
- **Analysis Collector** - For static analysis
- **GitHub Integration** - For GitHub webhooks

## Pipeline Configuration

### 1. Create New Pipeline Job
1. Click "New Item"
2. Enter job name: "FlyAway-Test-Suite"
3. Select "Pipeline"
4. Click "OK"

### 2. Configure Pipeline
1. **General Settings**:
   - Check "GitHub project"
   - Enter project URL
   - Add description

2. **Build Triggers**:
   - Poll SCM: `H/15 * * * *` (every 15 minutes)
   - Build periodically: `0 2 * * *` (daily at 2 AM)

3. **Pipeline Definition**:
   - Select "Pipeline script from SCM"
   - SCM: Git
   - Repository URL: Your Git repository
   - Script Path: `jenkins/Jenkinsfile`

### 3. Environment Variables
Set these in Jenkins → Manage Jenkins → Configure System:

```
APP_URL=http://localhost:8080/FlyAway
DB_HOST=localhost
DB_PORT=3306
DB_NAME=flyaway
DB_USER=root
DB_PASSWORD=password
```

## Pipeline Stages

The Jenkins pipeline includes these stages:

### 1. Checkout
- Clones the Git repository
- Checks out the specified branch

### 2. Setup Environment
- Installs required tools (Node.js, Maven, Chrome)
- Sets up Newman for API testing
- Configures Chrome for Selenium

### 3. Database Setup
- Starts MySQL service
- Creates database and tables
- Loads sample data

### 4. Build Application
- Builds FlyAway application with Maven
- Deploys to Tomcat (if available)

### 5. Unit Tests
- Runs TestNG unit tests
- Generates coverage reports
- Publishes TestNG results

### 6. API Tests
- Runs Postman collection with Newman
- Generates HTML reports
- Publishes API test results

### 7. Selenium Tests
- Runs Selenium WebDriver tests
- Captures screenshots on failure
- Publishes test reports

### 8. Integration Tests
- Tests application accessibility
- Validates API endpoints
- Performs end-to-end checks

### 9. Performance Tests
- Tests API response times
- Validates performance metrics
- Reports performance issues

## Test Reports

### Available Reports
1. **Unit Test Reports**: TestNG results and coverage
2. **API Test Reports**: Postman collection results
3. **Selenium Reports**: WebDriver test results
4. **Coverage Reports**: JaCoCo code coverage
5. **Performance Reports**: Response time metrics

### Accessing Reports
- Click on build number
- Click "Test Results" or specific report links
- View HTML reports in browser

## Email Notifications

### Configuration
1. Go to "Manage Jenkins" → "Configure System"
2. Find "Extended E-mail Notification"
3. Configure SMTP settings:
   - SMTP server: your-smtp-server.com
   - SMTP port: 587
   - Use SSL/TLS: true
   - Username: your-email@company.com
   - Password: your-password

### Notification Triggers
- **Success**: Sends success email to developers
- **Failure**: Sends failure email with error details
- **Unstable**: Sends notification for unstable builds

## Troubleshooting

### Common Issues

1. **Build Fails on Checkout**
   - Verify Git credentials
   - Check repository URL
   - Ensure Jenkins has access to repository

2. **Database Connection Fails**
   - Verify MySQL is running
   - Check database credentials
   - Ensure database exists

3. **Selenium Tests Fail**
   - Verify Chrome is installed
   - Check ChromeDriver version
   - Ensure application is accessible

4. **API Tests Fail**
   - Verify application is running
   - Check API endpoints
   - Validate environment variables

### Debug Mode
Enable debug logging:
1. Go to "Manage Jenkins" → "System Log"
2. Add logger: `org.jenkinsci.plugins.workflow.job.WorkflowRun`
3. Set level to FINE

## Best Practices

1. **Security**: Use Jenkins credentials for sensitive data
2. **Backup**: Regularly backup Jenkins configuration
3. **Monitoring**: Set up build monitoring and alerts
4. **Cleanup**: Configure build retention policies
5. **Documentation**: Keep pipeline documentation updated

## Integration with CI/CD

### GitHub Webhooks
1. Configure webhook in GitHub repository
2. Set webhook URL: `http://jenkins-url/github-webhook/`
3. Select events: Push, Pull Request

### Automated Deployment
Add deployment stage to pipeline:
```groovy
stage('Deploy') {
    steps {
        sh 'mvn deploy'
    }
}
```

## Support

For issues:
1. Check Jenkins logs
2. Review build console output
3. Verify environment configuration
4. Contact system administrator 