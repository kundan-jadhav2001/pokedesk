@echo off
echo ================================
echo Starting Pokemon Pokedex Frontend
echo ================================
echo.

cd frontend

echo Checking if Flutter is installed...
where flutter >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Flutter is not installed or not in PATH
    echo Please install Flutter from https://flutter.dev/
    pause
    exit /b 1
)

echo.
echo Installing dependencies...
call flutter pub get

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Failed to install dependencies!
    pause
    exit /b 1
)

echo.
echo ================================
echo Starting the app...
echo ================================
echo.
echo Choose platform:
echo 1. Chrome (Web)
echo 2. Windows Desktop
echo 3. Android Emulator
echo.
set /p choice="Enter choice (1-3): "

if "%choice%"=="1" (
    flutter run -d chrome
) else if "%choice%"=="2" (
    flutter run -d windows
) else if "%choice%"=="3" (
    flutter run -d emulator
) else (
    echo Invalid choice
    pause
)
