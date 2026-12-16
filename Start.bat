@echo off
setlocal
cd /d "%~dp0"
where javac >nul 2>&1
if errorlevel 1 (
    echo Bitte JDK 17 oder neuer installieren und javac zum PATH hinzufuegen.
    pause
    exit /b 1
)
if not exist out mkdir out
javac -encoding UTF-8 -d out -sourcepath src src/musik/Main.java src/zoo/ZooSpiel.java src/tests/EtappenTest.java
if errorlevel 1 (
    pause
    exit /b 1
)
choice /c 123 /m "1 Musik, 2 Zoo, 3 Tests"
if errorlevel 3 goto tests
if errorlevel 2 goto zoo
java -cp out musik.Main
goto ende
:zoo
java -cp out zoo.ZooSpiel
goto ende
:tests
java -cp out tests.EtappenTest
:ende
pause
