import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

/*
 * Лабораторная работа №7, вариант 3.
 * Программа выводит три строки: название группы, имя, любимый предмет.
 *
 * Компиляция и запуск (обязательно с указанием кодировки!):
 *   javac -encoding UTF-8 Lab7Variant3.java
 *   java -Dfile.encoding=UTF-8 Lab7Variant3
 * или просто скриптом run.bat / run.sh из этой папки.
 */
public class Lab7Variant3 {

    /**
     * Принудительно переключает System.out/System.err на UTF-8.
     *
     * Зачем это нужно: javac и JVM по умолчанию берут кодировку из системы
     * (в Windows часто cp1251 или ASCII), из-за чего русский текст в консоли
     * превращается в "??????". Здесь байты на выходе всегда UTF-8, независимо
     * от настроек JVM и локали.
     */
    static void setupUtf8Console() {
        try {
            System.setOut(new PrintStream(
                    new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
            System.setErr(new PrintStream(
                    new FileOutputStream(FileDescriptor.err), true, StandardCharsets.UTF_8));
        } catch (Exception e) {
            // Если что-то пошло не так — остаётся стандартный вывод, программа работает.
            System.err.println("Не удалось включить UTF-8: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        setupUtf8Console();

        System.out.println("Группа: ИС-21");
        System.out.println("Имя: Андрей");
        System.out.println("Любимый предмет: Программирование");
    }
}
