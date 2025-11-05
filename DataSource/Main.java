public class Main {
    public static void main(String[] args) {
        DataSource dataSource = new StorageDataSource("data.txt");

        DataSource decorated = new CompressDecorator(new EncryptionDecorator(dataSource));

        String original = "Salut, acesta este un text secret!";
        System.out.println("Original: " + original);

        decorated.writeData(original);

        String result = decorated.readData();
        System.out.println("Dupa citire (decriptat + decompresat): " + result);
    }
}
