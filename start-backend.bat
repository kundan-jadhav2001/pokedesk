@echo off
echo ================================
echo Starting Pokemon Pokedex Backend
echo ================================
echo.

cd backend

echo Checking if Gradle is installed...
where gradle >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Gradle is not installed or not in PATH
    echo Please install Gradle from https://gradle.org/install/
    pause
    exit /b 1
)

echo.
echo Building the backend...
call gradle clean bootJar

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Build failed!
    pause
    exit /b 1
)

echo.
echo ================================
echo Starting the server...
echo ================================
echo.

java -jar build\libs\pokedex-backend-1.0.0.jar

pause
