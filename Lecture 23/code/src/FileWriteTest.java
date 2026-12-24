import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;

public class FileWriteTest extends TestCase {

    private Path file;

    @Override
    protected void setUp() throws Exception {
        file = Files.createTempFile("test", ".txt");
    }

    @Override
    protected void executeTest() throws Exception {

        Files.write(file,
                "Hello".getBytes(StandardCharsets.UTF_8));

        String content = new String(
                Files.readAllBytes(file),
                StandardCharsets.UTF_8
        );

        assertTrue(
                content.equals("Hello"),
                "Incorrect file content"
        );
    }

    @Override
    protected void tearDown() throws Exception {

        if (file != null) {
            Files.deleteIfExists(file);
        }

        System.out.println("Temporary file cleaned up");
    }
}
