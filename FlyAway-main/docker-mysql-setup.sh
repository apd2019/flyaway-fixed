#!/bin/bash

# MySQL Docker Container Setup Script
# This script creates a MySQL container with custom username and password

# Configuration
MYSQL_ROOT_PASSWORD="your_root_password_here"
MYSQL_DATABASE="flyaway"
MYSQL_USER="flyaway_user"
MYSQL_PASSWORD="flyaway_password"
CONTAINER_NAME="flyaway-mysql"
MYSQL_PORT="3306"

echo "Setting up MySQL Docker container..."

# Stop and remove existing container if it exists
docker stop $CONTAINER_NAME 2>/dev/null || true
docker rm $CONTAINER_NAME 2>/dev/null || true

# Create and run MySQL container
docker run -d \
  --name $CONTAINER_NAME \
  -e MYSQL_ROOT_PASSWORD=$MYSQL_ROOT_PASSWORD \
  -e MYSQL_DATABASE=$MYSQL_DATABASE \
  -e MYSQL_USER=$MYSQL_USER \
  -e MYSQL_PASSWORD=$MYSQL_PASSWORD \
  -p $MYSQL_PORT:3306 \
  -v flyaway_mysql_data:/var/lib/mysql \
  mysql:8.0

echo "MySQL container started successfully!"
echo "Container name: $CONTAINER_NAME"
echo "Database: $MYSQL_DATABASE"
echo "Username: $MYSQL_USER"
echo "Password: $MYSQL_PASSWORD"
echo "Port: $MYSQL_PORT"
echo ""
echo "To connect to the database:"
echo "mysql -h localhost -P $MYSQL_PORT -u $MYSQL_USER -p$MYSQL_PASSWORD $MYSQL_DATABASE"
echo ""
echo "To stop the container: docker stop $CONTAINER_NAME"
echo "To start the container: docker start $CONTAINER_NAME" 