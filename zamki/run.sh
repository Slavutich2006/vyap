#!/usr/bin/env bash
# Запуск сайта "Замки Беларуси" на Linux/macOS.
# Использование: ./run.sh [порт]   (по умолчанию 8080)
set -e
cd "$(dirname "$0")"

PORT="${1:-8080}"

if ! command -v javac >/dev/null 2>&1; then
    echo "[ОШИБКА] Не найден javac. Установите JDK 8+ и добавьте его в PATH."
    exit 1
fi

mkdir -p out
echo "Компиляция..."
javac -encoding UTF-8 -d out src/*.java

echo "Запуск сервера на порту $PORT ..."
exec java -cp out MonumentServer "$PORT"
