# Лабораторная работа №11 — Вариант 3

**Тема:** Классы и объекты. Интерфейсы, абстрактные классы, принципы ООП (Java)

## Задание (вариант 3)

> Создать абстрактный класс `Shape` с абстрактным методом `area()`. Реализовать классы
> `Circle` и `Triangle`, которые наследуются от `Shape` и вычисляют площадь фигуры.

## Файлы

| Файл | Назначение |
|---|---|
| `variant3/Lab11Variant3.java` | Все классы и `main` в одном файле (удобно для сдачи) |

## Как собрать и запустить

```bash
cd lab11/variant3
javac Lab11Variant3.java
java Lab11Variant3
```

## Что демонстрирует программа

* **Абстрактный класс** `Shape`: поле `name`, конструктор, абстрактный метод `area()`,
  `toString()`. Создать `new Shape()` нельзя — это шаблон для наследников.
* **Наследование:** `Circle extends Shape`, `Triangle extends Shape`, вызов `super(name)`.
* **Полиморфизм:** массив `Shape[] shapes` содержит объекты разных классов,
  вызов `shape.area()` выбирает реализацию по фактическому типу объекта.
* **Формулы:** круг — `π·r²`; треугольник — формула Герона `√(p(p−a)(p−b)(p−c))`.
* **Инкапсуляция:** поля `private final`, доступ через конструктор и геттер `getName()`.
* **Валидация:** проверка положительных сторон и существования треугольника
  (`a + b > c` и т. д.) с выбросом `IllegalArgumentException`; ошибка перехватывается в `main`.

## Ожидаемый вывод

```
Areas of shapes (polymorphism via abstract class Shape):
  Circle     area() = 12.5664
  Triangle   area() = 6.0000
  Circle     area() = 0.7854
  Triangle   area() = 15.5885

Total area: 34.9402
Largest shape: Triangle with area 15.59

Validation check: A triangle with such sides does not exist
```
