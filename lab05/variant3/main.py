"""Лабораторная работа №5, вариант 3.

Сохранение данных о пользователе (имя, возраст, список хобби) в JSON-файл
и последующее чтение этого файла с выводом данных на экран.
"""

import json
import os

DATA_FILE = "user.json"


def save_user(user, path=DATA_FILE):
    """Записывает словарь user в JSON-файл."""
    with open(path, "w", encoding="utf-8") as f:
        json.dump(user, f, ensure_ascii=False, indent=4)
    print(f"Данные сохранены в файл {path}")


def load_user(path=DATA_FILE):
    """Читает JSON-файл и возвращает словарь пользователя."""
    with open(path, "r", encoding="utf-8") as f:
        return json.load(f)


def read_hobbies():
    """Спрашивает хобби через запятую и возвращает список."""
    raw = input("Перечислите хобби через запятую: ")
    return [hobby.strip() for hobby in raw.split(",") if hobby.strip()]


def main():
    user = {
        "name": input("Введите имя: ").strip(),
        "age": int(input("Введите возраст: ")),
        "hobbies": read_hobbies(),
    }

    save_user(user)

    try:
        loaded = load_user()
        print("\nПрочитано из файла:")
        print(f"  Имя:     {loaded['name']}")
        print(f"  Возраст: {loaded['age']}")
        print(f"  Хобби:   {', '.join(loaded['hobbies'])}")
    except FileNotFoundError:
        print(f"Ошибка: файл {DATA_FILE} не найден!")
    except (json.JSONDecodeError, KeyError) as e:
        print(f"Ошибка: файл повреждён или имеет неверный формат ({e})")


if __name__ == "__main__":
    main()
