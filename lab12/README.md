# Лабораторная работа №12 — Вариант 3

**Тема:** Обработка исключений. Работа с файлами: чтение, запись, сериализация (Java)

## Задание (вариант 3)

> Создать класс `Product` (название, цена). Реализовать сериализацию объекта в файл
> и последующее чтение обратно.

## Файлы

| Файл | Назначение |
|---|---|
| `variant3/Product.java` | Класс `Product`, реализует `Serializable` |
| `variant3/Lab12Variant3.java` | Сериализация/десериализация списка товаров |

## Как собрать и запустить

```bash
cd lab12/variant3
javac Product.java Lab12Variant3.java
java Lab12Variant3
```

После запуска в текущей папке появится файл `products.dat` (сериализованные объекты).

## Что демонстрирует программа

* **`Serializable`:** класс `Product` реализует интерфейс и содержит поля `name`, `price`;
  `serialVersionUID` задаёт версию класса, чтобы десериализация не ломалась
  при изменении класса.
* **Запись:** `ObjectOutputStream` поверх `FileOutputStream`, метод `writeObject`.
  Сериализуется `ArrayList<Product>` целиком.
* **Чтение:** `ObjectInputStream` + `readObject`, приведение типа `(List<Product>)`.
* **try-with-resources** — потоки закрываются автоматически.
* **Обработка исключений:** `IOException` (в т. ч. `FileNotFoundException`),
  `ClassNotFoundException`; отдельно демонстрируется попытка открыть несуществующий файл.
* **Аналитика после чтения:** подсчёт количества товаров и суммарной стоимости —
  значит, восстановлены именно объекты с полями.

## Ожидаемый вывод

```
Original list of products:
  Product{name='Laptop', price=2499.99}
  Product{name='Mouse', price=39.90}
  Product{name='Monitor', price=549.00}

Objects serialized to products.dat (1234 bytes)

Objects restored from the file:
  Product{name='Laptop', price=2499.99}
  Product{name='Mouse', price=39.90}
  Product{name='Monitor', price=549.00}

Products: 3, total price: 3088.89

Error handling check: file missing.dat not found (FileNotFoundException)
```

Размер файла в байтах (`1234`) у вас будет свой — он зависит от JVM.
