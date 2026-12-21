import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class WarehouseMock {
    static final Set<String> seen = ConcurrentHashMap.newKeySet();
    static final double failRate =
        Double.parseDouble(System.getenv().getOrDefault("FAIL_RATE", "0"));

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/shipments", ex -> {
            String key = ex.getRequestHeaders().getFirst("Idempotency-Key");
            int status;
            if (Math.random() < failRate) status = 503;
            else if (key == null || key.isBlank()) status = 400;
            else if (!seen.add(key)) status = 409;
            else status = 201;
            ex.sendResponseHeaders(status, -1);
            ex.close();
        });
        server.start();
        System.out.println("Warehouse mock on :8080, FAIL_RATE=" + failRate);
    }
}