#!/bin/bash

# FlyAway API Testing Script using Newman
# This script runs Postman collection tests via Newman CLI

echo "=========================================="
echo "FlyAway API Testing with Newman"
echo "=========================================="

# Check if Newman is installed
if ! command -v newman &> /dev/null; then
    echo "Newman is not installed. Installing Newman..."
    npm install -g newman
fi

# Check if Newman reporter is installed
if ! npm list -g newman-reporter-html &> /dev/null; then
    echo "Installing Newman HTML reporter..."
    npm install -g newman-reporter-html
fi

# Set variables
COLLECTION_FILE="FlyAway_API_Tests.postman_collection.json"
ENVIRONMENT_FILE="FlyAway_Environment.postman_environment.json"
REPORT_DIR="reports"
TIMESTAMP=$(date +"%Y%m%d_%H%M%S")

# Create reports directory
mkdir -p $REPORT_DIR

echo "Running API tests..."
echo "Collection: $COLLECTION_FILE"
echo "Timestamp: $TIMESTAMP"

# Run tests with Newman
newman run $COLLECTION_FILE \
    --environment $ENVIRONMENT_FILE \
    --reporters cli,html \
    --reporter-html-export "$REPORT_DIR/api-test-report-$TIMESTAMP.html" \
    --bail \
    --timeout-request 10000 \
    --timeout-script 10000

# Check exit code
if [ $? -eq 0 ]; then
    echo "=========================================="
    echo "✅ All tests passed successfully!"
    echo "=========================================="
    echo "Report generated: $REPORT_DIR/api-test-report-$TIMESTAMP.html"
else
    echo "=========================================="
    echo "❌ Some tests failed!"
    echo "=========================================="
    echo "Check the report for details: $REPORT_DIR/api-test-report-$TIMESTAMP.html"
    exit 1
fi 