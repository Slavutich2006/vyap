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
| [12](lab12/README.md) | Исключения, файлы, сериализация | Java | `Product` + сериализация в файл и обратно | `lab12/variant3/Product.java`, `lab12/variant3/Lab12Variant3.java` |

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

Java-лабы: **проще всего запускать скриптами** `run.bat` (Windows) или `run.sh` (Linux/macOS),
они сами подставляют нужную кодировку. Вручную:

```bash
cd lab07/variant3 && javac -encoding UTF-8 Lab7Variant3.java && java -Dfile.encoding=UTF-8 Lab7Variant3
cd lab08/variant3 && javac -encoding UTF-8 Lab8Variant3.java && java -Dfile.encoding=UTF-8 Lab8Variant3
cd lab09/variant3 && javac -encoding UTF-8 Lab9Variant3.java && java -Dfile.encoding=UTF-8 Lab9Variant3
cd lab10/variant3 && javac -encoding UTF-8 Lab10Variant3.java && java -Dfile.encoding=UTF-8 Lab10Variant3
cd lab11/variant3 && javac -encoding UTF-8 Lab11Variant3.java && java -Dfile.encoding=UTF-8 Lab11Variant3
cd lab12/variant3 && javac -encoding UTF-8 Product.java Lab12Variant3.java && java -Dfile.encoding=UTF-8 Lab12Variant3
```

## Проблема `???????` вместо русских букв

Встречается в Java-лабах, если компилировать без указания кодировки: `javac` читает
исходник в системной кодировке (Windows — `cp1251`/`ASCII`, онлайн-компиляторы — часто `ASCII`)
и заменяет кириллицу на `?` ещё на этапе компиляции.

Решения:

1. Запускать скриптом `run.bat` / `run.sh` (уже есть в каждой папке `variant3`).
2. Компилировать с `javac -encoding UTF-8`, запускать с `java -Dfile.encoding=UTF-8`.
3. В IntelliJ IDEA: `File Encodings → UTF-8` и `Additional command line parameters: -encoding UTF-8`.
4. В онлайн-компиляторе — переключить `Input encoding` на `UTF-8`; если нельзя,
   записать русские строки через `\uXXXX` (только ASCII, работает везде).

В коде лаб вывод дополнительно принудительно переводится на UTF-8 (`setupUtf8Console()`),
а числа печатаются через `Locale.US`, поэтому дробная часть выходит с точкой (`13.20`),
а не с запятой (`13,20`).

## Проверка

* Все Python-программы запущены и работают (вывод в README соответствует фактическому).
* Все Java-файлы разобраны синтаксическим парсером без ошибок; для запуска нужен JDK,
  которого в среде проверки не было, поэтому `.class` в репозиторий не добавлялись.
* `.gitignore` исключает байткод (`*.class`), сериализованные файлы (`*.dat`)
  и временные каталоги IDE.
