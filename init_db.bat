@echo off
echo Initializing Database...
mysql -u root < database.sql
if %errorlevel% neq 0 (
    echo.
    echo Error: Could not execute mysql command. 
    echo Please make sure MySQL is installed and 'mysql' is in your system PATH.
    echo Alternatively, you can manually import 'database.sql' using a tool like phpMyAdmin or MySQL Workbench.
    pause
    exit /b 1
)
echo Database initialized successfully!
pause
