import java.io.IOException;

public interface Exporter {
    public void export(String filePath, String content) throws IOException;
}
