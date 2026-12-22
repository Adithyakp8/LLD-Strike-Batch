import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.charset.StandardCharsets;

// Real Subject: loads the document and provides its content.
public class RealDocument implements Document {

    private final String content;

    public RealDocument(String fileName) throws IOException {
        System.out.println("Loading " + fileName + " from disk...");

        this.content = new String(
            Files.readAllBytes(Paths.get(fileName)),
            StandardCharsets.UTF_8
        );
    }

    @Override
    public String read() {
        return content;
    }
}
