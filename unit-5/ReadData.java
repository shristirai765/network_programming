import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Scanner;

public class ReadData {
    public static void main(String[] args) throws IOException {

    URL url = URI.create("https://www.tpointtech.com/java-networking").toURL();

    URLConnection connection = url.openConnection();

    try (InputStream input = connection.getInputStream();
    Scanner scanner = new Scanner(input)) {
        while (scanner.hasNextLine()) {
            System.out.println(scanner.nextLine());
        }
    }
    }
}