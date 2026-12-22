import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.util.stream.Collectors;

// Remote Proxy: represents a document hosted on another server.
public class RemoteDocumentProxy {

    private final String endpoint;

    public RemoteDocumentProxy(String endpoint) {
        this.endpoint = endpoint;
    }

    public String read() throws IOException {
        System.out.println("Fetching document from remote server...");

        return "Remote document content";

//        HttpURLConnection connection =
//            (HttpURLConnection) new URL(endpoint).openConnection();
//
//        connection.setConnectTimeout(3000);
//        connection.setReadTimeout(3000);
//
//        try (BufferedReader reader = new BufferedReader(
//                new InputStreamReader(
//                    connection.getInputStream(),
//                    StandardCharsets.UTF_8
//                )
//        )) {
//            return reader.lines()
//                         .collect(Collectors.joining("\n"));
//        } finally {
//            connection.disconnect();
//        }
    }
}
