@echo off
rem Запуск лабораторной работы на Windows без "???????" в консоли.
chcp 65001 >nul
cd /d "%~dp0"
javac -encoding UTF-8 Product.java Lab12Variant3.java
if errorlevel 1 goto :end
java -Dfile.encoding=UTF-8 -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 Lab12Variant3
:end
pause
