import java.io.*;

public class StorageDataSource implements DataSource {
    private String filename;

    public StorageDataSource(String filename) {
        this.filename = filename;
    }

    @Override
    public void writeData(String data) {
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write(data);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override
    public String readData() {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            return reader.lines().reduce("", (acc, line) -> acc + line);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
