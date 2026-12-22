import java.io.IOException;

// Protection Proxy: checks permissions before delegating.
public class ProtectionDocumentProxy implements Document {

    private final Document document;
    private final Role role;

    public ProtectionDocumentProxy(Document document, Role role) {
        this.document = document;
        this.role = role;
    }

    @Override
    public String read() throws IOException {
        if (role != Role.HR) {
            throw new SecurityException("Access denied!");
        }

        System.out.println("Access granted.");

        return document.read();
    }
}
