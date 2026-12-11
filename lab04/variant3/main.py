"""Лабораторная работа №4, вариант 3.

Базовый класс Shape с методом area(), наследники Circle и Square
переопределяют area(). Полиморфизм показан на списке фигур.
"""

import math


class Shape:
    """Базовая фигура."""

    def __init__(self, name="Фигура"):
        self.name = name

    def area(self):
        """Площадь фигуры. Переопределяется в наследниках."""
        raise NotImplementedError("Метод area() должен быть переопределён в наследнике")

    def __str__(self):
        return f"{self.name} с площадью {self.area():.2f}"


class Circle(Shape):
    def __init__(self, radius):
        super().__init__("Круг")
        self.radius = radius

    def area(self):
        return math.pi * self.radius ** 2


class Square(Shape):
    def __init__(self, side):
        super().__init__("Квадрат")
        self.side = side

    def area(self):
        return self.side ** 2


def main():
    shapes = [Circle(2), Square(3), Circle(0.5), Square(10)]

    print("Площади фигур (полиморфный вызов area()):")
    for shape in shapes:
        # Один и тот же вызов area() даёт разный результат —
        # это и есть полиморфизм.
        print(f"  {shape}")

    total = sum(shape.area() for shape in shapes)
    print(f"Суммарная площадь: {total:.2f}")


if __name__ == "__main__":
    main()
