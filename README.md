# Лабораторные работы по программированию — вариант 3

В репозитории — выполненные индивидуальные задания (вариант 3) по всем десяти
лабораторным работам. Исходные методички лежат в корне в виде `.docx`.

| Лаба | Тема | Язык | Задание варианта 3 | Файлы |
|---|---|---|---|---|
| [3](lab03/README.md) | Условия, циклы, функции | Python | Таблица умножения для введённого числа через `print_table(number)` | `lab03/variant3/main.py` |
| [4](lab04/README.md) | Классы, наследование, полиморфизм | Python | `Shape` → `Circle`, `Square`, полиморфный `area()` | `lab04/variant3/main.py` |
| [5](lab05/README.md) | Исключения, файлы, JSON | Python | Сохранение и чтение данных пользователя в JSON | `lab05/variant3/main.py` |
| [6](lab06/README.md) | Списки, словари, множества, regex | Python | Множество уникальных слов из списка строк | `lab06/variant3/main.py` |
| [7](lab07/README.md) | JDK, IDE, первая программа | Java | Три строки: группа, имя, любимый предмет | `lab07/variant3/Lab7Variant3.java` |
| [8](lab08/README.md) | Примитивные и ссылочные типы | Java | Массив из 5 чисел: сумма и среднее | `lab08/variant3/Lab8Variant3.java` |
| [9](lab09/README.md) | Условия, циклы, методы | Java | `factorial(int n)` через `while` | `lab09/variant3/Lab9Variant3.java` |
| [10](lab10/README.md) | Массивы, ArrayList/HashSet/HashMap | Java | `ArrayList` городов: добавить, вывести, удалить | `lab10/variant3/Lab10Variant3.java` |
| [11](lab11/README.md) | ООП, интерфейсы, абстрактные классы | Java | Абстрактный `Shape` → `Circle`, `Triangle` | `lab11/variant3/Lab11Variant3.java` |
| [12](lab12/README.md) | Исключения, файлы, сериализация | Java | `Product` + сериализация в файл и обратно | `lab12/variant3/Lab12Variant3.java` (оба класса в одном файле) |

В каждой папке `labNN/README.md` — пояснения по коду, команды запуска и ожидаемый вывод.

## Требования

* **Python 3.8+** (используется только стандартная библиотека: `json`, `re`, `math`, `os`).
* **JDK 17+** для лабораторных 7–12 (`javac` и `java` в `PATH`).

## Быстрый запуск

Python-лабы:

```bash
python3 lab03/variant3/main.py
python3 lab04/variant3/main.py
python3 lab05/variant3/main.py
python3 lab06/variant3/main.py
```

Java-лабы (компилируются любым JDK от 8-й версии, все сообщения программ — на английском):

```bash
cd lab07/variant3 && javac Lab7Variant3.java && java Lab7Variant3
cd lab08/variant3 && javac Lab8Variant3.java && java Lab8Variant3
cd lab09/variant3 && javac Lab9Variant3.java && java Lab9Variant3
cd lab10/variant3 && javac Lab10Variant3.java && java Lab10Variant3
cd lab11/variant3 && javac Lab11Variant3.java && java Lab11Variant3
cd lab12/variant3 && javac Lab12Variant3.java && java Lab12Variant3
```

> В онлайн-компиляторе достаточно вставить содержимое `.java` в редактор и нажать Run:
> никаких дополнительных флагов кодировки не нужно, потому что текст программ содержит
> только ASCII-символы, а числа печатаются через `Locale.US` (точка, а не запятая).

## Запуск в VS Code

* **Java-лабы.** Проще всего установить расширение **Extension Pack for Java**, открыть
  папку `vyap` (`File → Open Folder…`) и нажать ▷ Run в открытом файле лабы.
  Без расширений: откройте терминал (`Ctrl+~`) и выполните `cd lab12/variant3 && javac Lab12Variant3.java && java Lab12Variant3`.
  Готовые настройки `.vscode/tasks.json` и `.vscode/launch.json` уже в репозитории:
  `Ctrl+Shift+B` компилирует все `.java` в папке открытого файла, `F5` запускает лабу.
  Подробная инструкция — в [README лабы 12](lab12/README.md#запуск-в-vs-code).
* **Python-лабы.** Нужно расширение **Python**, запуск — ▷ Run в `main.py`
  или в терминале `python3 lab03/variant3/main.py`.

## Пояснения

* В каждом `labNN/README.md` есть раздел **«Разбор кода»** — что делает программа,
  зачем нужны конкретные конструкции языка, какие типичные ошибки встречаются.
  Всё на русском языке.
* Текст, который **печатают** Java-программы, оставлен на английском (латиницей).
  Причина практическая: если компилятор работает не в UTF-8 (Windows, онлайн-компиляторы),
  кириллица в строковых литералах превращается в `???????` ещё на этапе компиляции,
  и исправить это настройками консоли уже нельзя. Латиница выглядит одинаково везде.
* В Python-лабах (3–6) такой проблемы нет: файл читается интерпретатором как UTF-8,
  поэтому там и сообщения, и пояснения на русском.

## Проверка

* Все Python-программы запущены и работают (вывод в README соответствует фактическому).
* Все Java-файлы разобраны синтаксическим парсером без ошибок; в строковых литералах нет
  ни одного не-ASCII символа, поэтому `???????` в консоли невозможны; используется только
  API, доступное в Java 8+ (нет `var`, `List.of`, `PrintStream(..., Charset)` и т. п.).
  `.class` в репозиторий не добавлялись.
* `.gitignore` исключает байткод (`*.class`), сериализованные файлы (`*.dat`)
  и временные каталоги IDE.
