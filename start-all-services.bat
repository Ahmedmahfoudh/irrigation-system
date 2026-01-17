@echo off
echo ========================================
echo Demarrage du Systeme d'Irrigation
echo ========================================
echo.

echo [1/6] Kafka et Zookeeper deja actifs...
echo.

echo [2/6] Demarrage Config Server (port 8888)...
start "Config Server" cmd /k "cd backend\config-server && mvn spring-boot:run"
timeout /t 20 /nobreak >nul

echo [3/6] Demarrage Eureka Server (port 8761)...
start "Eureka Server" cmd /k "cd backend\eureka-server && mvn spring-boot:run"
timeout /t 30 /nobreak >nul

echo [4/6] Demarrage API Gateway (port 8080)...
start "API Gateway" cmd /k "cd backend\gateway-service && mvn spring-boot:run"
timeout /t 20 /nobreak >nul

echo [5/6] Demarrage Capteurs Service (port 8081)...
start "Capteurs Service" cmd /k "cd backend\capteurs-service && mvn spring-boot:run"
timeout /t 15 /nobreak >nul

echo [6/6] Demarrage Irrigation Service (port 8082)...
start "Irrigation Service" cmd /k "cd backend\irrigation-service && mvn spring-boot:run"

echo.
echo ========================================
echo Tous les services sont en cours de demarrage!
echo.
echo Attendez 2-3 minutes que tous les services soient prets
echo.
echo URLs importantes:
echo - Eureka Dashboard: http://localhost:8761
echo - API Gateway: http://localhost:8080
echo - Config Server: http://localhost:8888
echo.
echo Pour demarrer le frontend Angular:
echo   cd frontend\irrigation-ui
echo   npm install
echo   npm start
echo.
echo Frontend sera disponible sur: http://localhost:4200
echo ========================================
pause
