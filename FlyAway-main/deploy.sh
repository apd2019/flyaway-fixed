#!/bin/bash

echo "========================================"
echo "FlyAway Deployment Script"
echo "========================================"

echo ""
echo "1. Cleaning previous build..."
mvn clean

echo ""
echo "2. Building project..."
mvn package

if [ $? -ne 0 ]; then
    echo ""
    echo "ERROR: Build failed! Please check the errors above."
    exit 1
fi

echo ""
echo "3. Build successful! WAR file created at target/FlyAway.war"
echo ""
echo "4. To deploy to Tomcat:"
echo "   - Copy target/FlyAway.war to {TOMCAT_HOME}/webapps/"
echo "   - Start Tomcat server"
echo "   - Access application at http://localhost:8080/FlyAway/"
echo ""
echo "========================================"
echo "Deployment script completed!"
echo "========================================" 