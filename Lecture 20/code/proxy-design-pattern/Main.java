import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.io.OutputStream;

public class Main {

    public static void main(String[] args) throws Exception {

        String fileName = "salary-report.txt";

        // 1. Virtual Proxy
        System.out.println("--- Virtual Proxy ---");

        Document lazyDocument =
            new VirtualDocumentProxy(fileName);

        System.out.println("Proxy created. Document not yet loaded.");
        System.out.println(lazyDocument.read());
        System.out.println(lazyDocument.read());


        // 2. Protection Proxy
        System.out.println("\n--- Protection Proxy ---");

        Document protectedDocument =
            new ProtectionDocumentProxy(
                new VirtualDocumentProxy(fileName),
                Role.EMPLOYEE
            );

        try {
            System.out.println(protectedDocument.read());
        } catch (SecurityException e) {
            System.out.println(e.getMessage());
        }

        Document hrDocument =
            new ProtectionDocumentProxy(
                new VirtualDocumentProxy(fileName),
                Role.HR
            );

        System.out.println(hrDocument.read());


        // 3. Remote Proxy
        System.out.println("\n--- Remote Proxy ---");

        RemoteDocumentProxy remoteDocument = new RemoteDocumentProxy("http://127.0.0.1:");

        System.out.println(remoteDocument.read());
    }
}
