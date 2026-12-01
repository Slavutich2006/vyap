/*
 * Лабораторная работа №7, вариант 3.
 * Программа выводит три строки: название группы, имя и любимый предмет.
 *
 * Сообщения программы (то, что печатается в консоль) намеренно оставлены латиницей:
 * при компиляции не в UTF-8 кириллица превращается в "???????". Пояснения - в README.md.
 *
 * Компиляция и запуск:
 *   javac Lab7Variant3.java
 *   java Lab7Variant3
 */
public class Lab7Variant3 {

    /**
     * Точка входа программы. JVM вызывает именно этот метод.
     * static - вызов без создания объекта, void - ничего не возвращает,
     * String[] args - аргументы командной строки.
     */
    public static void main(String[] args) {
        // Замените значения на свои: группа, имя, любимый предмет.
        System.out.println("Group: IS-21");
        System.out.println("Name: Andrey");
        System.out.println("Favourite subject: Programming");
    }
}
