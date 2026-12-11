@echo off
rem ============================================================
rem  Запуск сайта "Замки Беларуси" на Windows (двойной клик).
rem  1) Проверяет наличие JDK
rem  2) Компилирует src\*.java в out\
rem  3) Запускает сервер и открывает браузер
rem ============================================================
setlocal
chcp 65001 >nul
cd /d "%~dp0"

where javac >nul 2>nul
if errorlevel 1 (
    echo [ОШИБКА] Не найден javac. Установите JDK 8 или новее
    echo          и добавьте его папку bin в переменную PATH.
    echo          Скачать бесплатно: https://adoptium.net
    echo.
    pause
    exit /b 1
)

if not exist out mkdir out

echo Компиляция...
javac -encoding UTF-8 -d out src\*.java
if errorlevel 1 (
    echo.
    echo [ОШИБКА] Компиляция не удалась, текст ошибки выше.
    pause
    exit /b 1
)

set PORT=8080
if not "%~1"=="" set PORT=%~1

echo.
echo Запуск сервера на порту %PORT% ...
start "" http://localhost:%PORT%
java -cp out MonumentServer %PORT%

echo.
echo Сервер остановлен.
pause
