# Лабораторная работа №10 — Вариант 3

**Тема:** Одномерные и многомерные массивы. Коллекции ArrayList, HashSet, HashMap (Java)

## Задание (вариант 3)

> Использовать `ArrayList` для хранения списка городов. Добавить несколько городов,
> вывести весь список, удалить один элемент и снова вывести список.

## Файлы

| Файл | Назначение |
|---|---|
| `variant3/Lab10Variant3.java` | Исходный код программы |

## Как собрать и запустить

```bash
cd lab10/variant3
javac Lab10Variant3.java
java Lab10Variant3
```

## Что демонстрирует программа

* **Создание и заполнение** `ArrayList<String> cities` методом `add`.
* **Вывод списка** с индексами через цикл `for` (метод `printCities`).
* **Доступ по индексу:** `get(0)`, `get(size() - 1)`, а также `indexOf` и `contains`.
* **Удаление:**
  * по индексу — `cities.remove(2)` возвращает удалённый элемент;
  * по значению — `cities.remove("Grodno")`.
* **Изменение динамического размера:** в отличие от массива, `ArrayList` сам расширяется;
  дополнительно показаны `Collections.sort` и вставка по индексу `add(0, ...)`.

## Ожидаемый вывод (сокращённо)

```
List of cities (total 5):
  1. Minsk
  2. Gomel
  3. Brest
  4. Grodno
  5. Vitebsk

First element: Minsk
Last element: Vitebsk
Index of "Brest": 2
Does the list contain "Mogilev"? false

Removed city: Brest
List after removal (total 3):
  1. Minsk
  2. Gomel
  3. Vitebsk
...
Final size of the list: 4
```
