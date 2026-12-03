@echo off
cd /d %~dp0
where java >nul 2>nul || (echo No se encontro Java. Instala el JDK 17. & pause & exit /b)
set "MVN=mvn"
where mvn >nul 2>nul && goto run
set "MVN=C:\Laboratorio13\maven\bin\mvn.cmd"
if exist "%MVN%" goto run
set "MVN=%~dp0maven\bin\mvn.cmd"
if exist "%MVN%" goto run
echo Descargando Maven...
powershell -NoProfile -Command "Invoke-WebRequest https://archive.apache.org/dist/maven/maven-3/3.9.9/binaries/apache-maven-3.9.9-bin.zip -OutFile maven.zip; Expand-Archive maven.zip -DestinationPath .; Rename-Item apache-maven-3.9.9 maven; Remove-Item maven.zip"
:run
call :lanzar config-server 40
call :lanzar eureka-server 30
call :lanzar categoria-service 30
call :lanzar producto-service 30
call :lanzar cliente-service 30
call :lanzar pedido-service 30
call :lanzar gateway-service 1
echo Listo
pause
exit /b
:lanzar
start "%1" cmd /k "cd microservicios\%1 && "%MVN%" spring-boot:run"
timeout /t %2 >nul
exit /b
