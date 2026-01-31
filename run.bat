@echo off
if not exist bin mkdir bin
echo Compiling...
javac -cp ".;mysql-connector-j-9.5.0.jar" -sourcepath src -d bin src/com/gamezone/Main.java
if %errorlevel% neq 0 (
    echo Compilation failed.
    pause
    exit /b %errorlevel%
)

echo Running...
java -cp "bin;mysql-connector-j-9.5.0.jar" com.gamezone.Main
pause
