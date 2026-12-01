#!/usr/bin/env bash
# Запуск лабораторной работы на Linux/macOS.
set -e
cd "$(dirname "$0")"
javac -encoding UTF-8 Product.java Lab12Variant3.java
java -Dfile.encoding=UTF-8 Lab12Variant3
