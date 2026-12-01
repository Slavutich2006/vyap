# Лабораторная работа №9 — Вариант 3

**Тема:** Условия, циклы и методы. Перегрузка методов (Java)

## Задание (вариант 3)

> Реализовать метод `factorial(int n)`, который вычисляет факториал числа через цикл `while`.

## Файлы

| Файл | Назначение |
|---|---|
| `variant3/Lab9Variant3.java` | Исходный код программы |

## Как собрать и запустить

```bash
cd lab09/variant3
javac Lab9Variant3.java
java Lab9Variant3
```

## Что демонстрирует программа

* **Метод** `public static long factorial(int n)` — цикл `while (i <= n)`, тип `long`,
  чтобы вместить значения до 20!.
* **Валидация:** для `n < 0` выбрасывается `IllegalArgumentException`
  (факториал не определён), для `n > 20` выводится предупреждение о переполнении `long`.
* **Ввод с клавиатуры:** `Scanner.nextInt()` + обработка `InputMismatchException`.
* **try / catch / finally:** ошибки ввода и валидации обрабатываются, `scanner.close()`
  выполняется в `finally`.
* **Цикл for** — дополнительный вывод значений факториала от 0 до `n` для проверки.

## Пример работы

```
Enter a non-negative integer: 5
Factorial 5! = 120

Check on a range of values:
  0! = 1
  1! = 1
  2! = 2
  3! = 6
  4! = 24
  5! = 120
```

Некорректный ввод:

```
Enter a non-negative integer: abc
Error: an integer is required!
```
