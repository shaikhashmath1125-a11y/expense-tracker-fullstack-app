@echo off
start "Backend Server" cmd /k "cd /d %~dp0server && mvn spring-boot:run"
timeout /t 8 /nobreak >nul
start "Frontend Client" cmd /k "cd /d %~dp0client && npm run dev"
timeout /t 3 /nobreak >nul
start http://localhost:5173/
