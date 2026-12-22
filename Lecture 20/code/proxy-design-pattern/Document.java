import java.io.IOException;

// Subject: common interface for the real object and its proxies.
public interface Document {
    String read() throws IOException;
}
