import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.net.InetSocketAddress;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Веб-сайт «Энциклопедия памятников Республики Беларусь» на чистом Java
 * (встроенный HTTP-сервер com.sun.net.httpserver, без внешних зависимостей).
 *
 * Версия адаптирована под Windows:
 *  - каталог web/ находится от расположения самого класса (или от текущего каталога),
 *    поэтому сайт запускается из любой папки, а не только из корня проекта;
 *  - порт можно задать аргументом или переменной окружения PORT;
 *  - адрес привязки можно задать аргументом / переменной HOST (по умолчанию 0.0.0.0);
 *  - при старте печатается понятная диагностика, если каталог web/ не найден.
 *
 * Запуск:
 *   javac -d out src\*.java
 *   java -cp out MonumentServer            (порт 8080)
 *   java -cp out MonumentServer 9090       (другой порт)
 * Открыть в браузере: http://localhost:8080
 */
public class MonumentServer {

    private static final int DEFAULT_PORT = 8080;
    private static final String DEFAULT_HOST = "0.0.0.0";
    private static final String WEB_DIR_NAME = "web";

    private final Path webDir;
    private final List<Monument> monuments;
    private final List<String> categories;

    public MonumentServer(Path webDir, List<Monument> monuments) {
        this.webDir = webDir;
        this.monuments = monuments;
        this.categories = MonumentData.categories(monuments);
    }

    /**
     * Переключает консольный вывод на UTF-8, чтобы русские сообщения сервера
     * читались и в Windows (в паре с "chcp 65001" из run.bat), и в Linux/macOS.
     * Если кодировка не поддерживается, остаётся стандартный вывод.
     */
    private static void setupConsole() {
        try {
            PrintStream out = new PrintStream(System.out, true, "UTF-8");
            System.setOut(out);
            PrintStream err = new PrintStream(System.err, true, "UTF-8");
            System.setErr(err);
        } catch (Exception ignored) {
            // остаётся стандартный вывод — сайт работает в любом случае
        }
    }

    public static void main(String[] args) {
        setupConsole();
        int port = DEFAULT_PORT;
        String host = System.getenv().getOrDefault("HOST", DEFAULT_HOST);
        if (args.length > 0) {
            try {
                port = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("Порт должен быть числом, получено: " + args[0]);
                System.exit(1);
            }
        } else if (System.getenv("PORT") != null) {
            try {
                port = Integer.parseInt(System.getenv("PORT"));
            } catch (NumberFormatException ignored) {
                // остаётся порт по умолчанию
            }
        }

        Path webDir = findWebDir();
        if (webDir == null) {
            System.err.println("Не найден каталог \"" + WEB_DIR_NAME + "\" с данными сайта.");
            System.err.println("Запускайте программу из папки проекта (там, где лежат папки src и web),");
            System.err.println("либо укажите путь вторым аргументом: java -cp out MonumentServer 8080 D:\\zamki\\web");
            if (args.length > 1) {
                webDir = Paths.get(args[1]);
            } else {
                System.exit(1);
            }
        }

        try {
            List<Monument> monuments = MonumentData.load(
                    webDir.resolve("data").resolve("monuments.tsv"),
                    webDir.resolve("img"));
            MonumentServer server = new MonumentServer(webDir, monuments);
            server.start(host, port);
        } catch (IOException e) {
            System.err.println("Не удалось прочитать данные сайта: " + e.getMessage());
            System.err.println("Проверьте, что файл " + webDir.resolve("data").resolve("monuments.tsv") + " существует.");
            System.exit(1);
        }
    }

    /**
     * Ищет каталог web/ в трёх местах, чтобы сайт запускался из любой папки:
     * 1) текущий каталог (как было в исходной версии);
     * 2) каталог, из которого запущена программа (cp out запускается из корня проекта);
     * 3) каталог рядом с .class-файлами (например, out\..\web).
     */
    private static Path findWebDir() {
        Path cwd = Paths.get("").toAbsolutePath();
        Path candidate = cwd.resolve(WEB_DIR_NAME);
        if (Files.isDirectory(candidate)) {
            return candidate;
        }
        Path parent = cwd.getParent();
        if (parent != null && Files.isDirectory(parent.resolve(WEB_DIR_NAME))) {
            return parent.resolve(WEB_DIR_NAME);
        }
        try {
            Path codeSource = Paths.get(MonumentServer.class.getProtectionDomain()
                    .getCodeSource().getLocation().toURI());
            Path base = Files.isDirectory(codeSource) ? codeSource : codeSource.getParent();
            if (base != null) {
                if (Files.isDirectory(base.resolve(WEB_DIR_NAME))) {
                    return base.resolve(WEB_DIR_NAME);
                }
                if (base.getParent() != null && Files.isDirectory(base.getParent().resolve(WEB_DIR_NAME))) {
                    return base.getParent().resolve(WEB_DIR_NAME);
                }
            }
        } catch (Exception ignored) {
            // если путь к классам определить не удалось, просто идём дальше
        }
        return null;
    }

    public void start(String host, int port) throws IOException {
        HttpServer http = HttpServer.create(new InetSocketAddress(host, port), 0);
        http.createContext("/", this::route);
        http.start();
        System.out.println("Сайт «Энциклопедия памятников Беларуси» запущен.");
        System.out.println("  Адрес в браузере: http://localhost:" + port);
        System.out.println("  Каталог сайта:    " + webDir);
        System.out.println("  Памятников:       " + monuments.size());
        System.out.println("  Категории:        " + categories);
        System.out.println("Остановить сервер: Ctrl + C");
    }

    /** Единая точка входа: маршрутизация запросов. */
    private void route(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();
        try {
            if (path.equals("/") || path.equals("/index.html")) {
                sendHtml(exchange, HtmlRenderer.renderIndex(monuments, categories));
            } else if (path.startsWith("/monument/")) {
                String id = path.substring("/monument/".length());
                Monument m = findById(id);
                if (m == null) {
                    sendHtml(exchange, 404, HtmlRenderer.renderNotFound());
                } else {
                    sendHtml(exchange, HtmlRenderer.renderMonument(m, monuments));
                }
            } else if (path.equals("/api/monuments")) {
                Map<String, String> params = queryParams(exchange.getRequestURI().getRawQuery());
                List<Monument> found = MonumentData.search(monuments, params.get("q"), params.get("cat"));
                sendJson(exchange, HtmlRenderer.toJson(found));
            } else if (path.equals("/style.css")) {
                sendFile(exchange, webDir.resolve("style.css"), "text/css; charset=UTF-8");
            } else if (path.startsWith("/img/")) {
                // path.substring(1) -> "img/xxx.jpg", resolve безопасно склеивает путь
                Path img = webDir.resolve(path.substring(1)).normalize();
                if (!img.startsWith(webDir) || !Files.exists(img)) {
                    sendHtml(exchange, 404, HtmlRenderer.renderNotFound());
                } else {
                    sendFile(exchange, img, "image/jpeg");
                }
            } else {
                sendHtml(exchange, 404, HtmlRenderer.renderNotFound());
            }
        } catch (Exception e) {
            sendText(exchange, 500, "Внутренняя ошибка: " + e.getMessage());
        } finally {
            exchange.close();
        }
    }

    private Monument findById(String id) {
        for (Monument m : monuments) {
            if (m.getId().equals(id)) return m;
        }
        return null;
    }

    /** Разбор query-параметров вида ?q=мир&cat=Замки. */
    private Map<String, String> queryParams(String rawQuery) {
        Map<String, String> params = new HashMap<>();
        if (rawQuery == null || rawQuery.trim().isEmpty()) return params;
        for (String pair : rawQuery.split("&")) {
            int eq = pair.indexOf('=');
            if (eq > 0) {
                String key = URLDecoder.decode(pair.substring(0, eq), StandardCharsets.UTF_8);
                String value = URLDecoder.decode(pair.substring(eq + 1), StandardCharsets.UTF_8);
                params.put(key, value);
            }
        }
        return params;
    }

    private void sendHtml(HttpExchange ex, String html) throws IOException {
        sendHtml(ex, 200, html);
    }

    private void sendHtml(HttpExchange ex, int code, String html) throws IOException {
        byte[] body = html.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
        ex.sendResponseHeaders(code, body.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(body);
        }
    }

    private void sendJson(HttpExchange ex, String json) throws IOException {
        byte[] body = json.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
        ex.sendResponseHeaders(200, body.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(body);
        }
    }

    private void sendFile(HttpExchange ex, Path file, String contentType) throws IOException {
        byte[] body = Files.readAllBytes(file);
        ex.getResponseHeaders().set("Content-Type", contentType);
        ex.sendResponseHeaders(200, body.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(body);
        }
    }

    private void sendText(HttpExchange ex, int code, String text) throws IOException {
        byte[] body = text.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
        ex.sendResponseHeaders(code, body.length);
        try (OutputStream os = ex.getResponseBody()) {
            os.write(body);
        }
    }
}
