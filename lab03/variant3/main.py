"""Лабораторная работа №3, вариант 3.

Вывод таблицы умножения для числа, введённого пользователем, от 1 до 10.
Используются цикл for и отдельная функция print_table(number).
"""


def print_table(number):
    """Печатает таблицу умножения для number от 1 до 10."""
    print(f"Таблица умножения на {number}:")
    for i in range(1, 11):
        print(f"{number} x {i} = {number * i}")


def read_number(prompt="Введите число: "):
    """Читает целое число с клавиатуры, повторяет запрос при ошибке ввода."""
    while True:
        try:
            return int(input(prompt))
        except ValueError:
            print("Ошибка: нужно ввести целое число. Попробуйте ещё раз.")


def main():
    number = read_number()
    print_table(number)


if __name__ == "__main__":
    main()
