@echo off
REM FlyAway API Testing Script using Newman (Windows)
REM This script runs Postman collection tests via Newman CLI

echo ==========================================
echo FlyAway API Testing with Newman
echo ==========================================

REM Check if Newman is installed
newman --version >nul 2>&1
if %errorlevel% neq 0 (
    echo Newman is not installed. Installing Newman...
    npm install -g newman
)

REM Check if Newman reporter is installed
npm list -g newman-reporter-html >nul 2>&1
if %errorlevel% neq 0 (
    echo Installing Newman HTML reporter...
    npm install -g newman-reporter-html
)

REM Set variables
set COLLECTION_FILE=FlyAway_API_Tests.postman_collection.json
set ENVIRONMENT_FILE=FlyAway_Environment.postman_environment.json
set REPORT_DIR=reports
set TIMESTAMP=%date:~-4,4%%date:~-10,2%%date:~-7,2%_%time:~0,2%%time:~3,2%%time:~6,2%
set TIMESTAMP=%TIMESTAMP: =0%

REM Create reports directory
if not exist %REPORT_DIR% mkdir %REPORT_DIR%

echo Running API tests...
echo Collection: %COLLECTION_FILE%
echo Timestamp: %TIMESTAMP%

REM Run tests with Newman
newman run %COLLECTION_FILE% --environment %ENVIRONMENT_FILE% --reporters cli,html --reporter-html-export "%REPORT_DIR%\api-test-report-%TIMESTAMP%.html" --bail --timeout-request 10000 --timeout-script 10000

REM Check exit code
if %errorlevel% equ 0 (
    echo ==========================================
    echo ✅ All tests passed successfully!
    echo ==========================================
    echo Report generated: %REPORT_DIR%\api-test-report-%TIMESTAMP%.html
) else (
    echo ==========================================
    echo ❌ Some tests failed!
    echo ==========================================
    echo Check the report for details: %REPORT_DIR%\api-test-report-%TIMESTAMP%.html
    exit /b 1
)

pause 