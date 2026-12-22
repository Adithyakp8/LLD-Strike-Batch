import java.io.IOException;

// Virtual Proxy: creates the expensive object only when required.
public class VirtualDocumentProxy implements Document {

    private final String fileName;
    private RealDocument realDocument;

    public VirtualDocumentProxy(String fileName) {
        this.fileName = fileName;
    }

    @Override
    public synchronized String read() throws IOException {
        if (realDocument == null) {
            realDocument = new RealDocument(fileName);
        }

        return realDocument.read();
    }
}
