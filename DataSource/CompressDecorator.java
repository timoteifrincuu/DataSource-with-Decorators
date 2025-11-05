import java.io.*;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.InflaterInputStream;
import java.util.Base64;

public class CompressDecorator extends BaseDataSourceDecorator {

    public CompressDecorator(DataSource source) {
        super(source);
    }

    @Override
    public void writeData(String data) {
        String compressedData = compress(data);
        super.writeData(compressedData);
    }

    @Override
    public String readData() {
        String data = super.readData();
        return decompress(data);
    }

    private String compress(String data) {
        try (ByteArrayOutputStream bout = new ByteArrayOutputStream();
             DeflaterOutputStream dos = new DeflaterOutputStream(bout)) {

            dos.write(data.getBytes());
            dos.close();
            return Base64.getEncoder().encodeToString(bout.toByteArray());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private String decompress(String data) {
        try (ByteArrayInputStream bin = new ByteArrayInputStream(Base64.getDecoder().decode(data));
             InflaterInputStream iin = new InflaterInputStream(bin);
             ByteArrayOutputStream bout = new ByteArrayOutputStream()) {

            byte[] buffer = new byte[256];
            int len;
            while ((len = iin.read(buffer)) > 0) {
                bout.write(buffer, 0, len);
            }
            return bout.toString();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
