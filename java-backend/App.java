import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.io.OutputStream;
import java.time.LocalDateTime;

public class App {
    static void log(String level, String msg) {
        System.out.println("{\"time\":\"" + LocalDateTime.now() + "\",\"level\":\"" + level +
            "\",\"service\":\"java-backend\",\"msg\":\"" + msg + "\"}");
    }

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);

        server.createContext("/health", exchange -> {
            log("INFO", "health check OK");
            String resp = "{\"status\":\"UP\"}";
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, resp.length());
            OutputStream os = exchange.getResponseBody();
            os.write(resp.getBytes());
            os.close();
        });

        server.createContext("/", exchange -> {
            log("INFO", "root endpoint hit");
            String resp = "{\"message\":\"Hello from Java backend\",\"service\":\"java-backend\"}";
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, resp.length());
            OutputStream os = exchange.getResponseBody();
            os.write(resp.getBytes());
            os.close();
        });

        server.start();
        log("INFO", "server started on port 8080");
    }
}
