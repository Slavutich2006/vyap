"""Лабораторная работа №6, вариант 3.

Принимает список строк и формирует множество всех уникальных слов.
Дополнительно печатается статистика по исходным строкам.
"""

import re


def unique_words(strings):
    """Возвращает множество уникальных слов (без учёта регистра) из списка строк."""
    words = set()
    for line in strings:
        # Ищем слова любой длины, состоящие из русских или латинских букв,
        # цифр и дефиса: знаки препинания в множество не попадают.
        for word in re.findall(r"[А-Яа-яЁёA-Za-z0-9-]+", line.lower()):
            words.add(word)
    return words


def main():
    lines = [
        "Python — это мощный язык программирования.",
        "Python используется для анализа данных и машинного обучения.",
        "Язык Python простой, а мощный функционал делает его популярным!",
        "Машинное обучение и анализ данных — интересные задачи.",
    ]

    print("Исходные строки:")
    for i, line in enumerate(lines, 1):
        print(f"  {i}) {line}")

    words = unique_words(lines)

    print(f"\nВсего строк: {len(lines)}")
    total_words = sum(len(re.findall(r"[А-Яа-яЁёA-Za-z0-9-]+", line)) for line in lines)
    print(f"Всего слов (с повторами): {total_words}")
    print(f"Уникальных слов: {len(words)}")
    print("\nУникальные слова (по алфавиту):")
    print("  " + ", ".join(sorted(words)))

    # Пример практического применения множеств: слова, встречающиеся
    # более чем в одной строке.
    per_line = [
        set(re.findall(r"[А-Яа-яЁёA-Za-z0-9-]+", line.lower()))
        for line in lines
    ]
    repeated = {
        word
        for word in words
        if sum(word in line_words for line_words in per_line) > 1
    }
    print("\nСлова, встречающиеся более чем в одной строке: "
          + ", ".join(sorted(repeated)))


if __name__ == "__main__":
    main()
