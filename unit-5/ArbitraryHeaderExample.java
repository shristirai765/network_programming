import java.net.*;

public class ArbitraryHeaderExample {
    public static void main(String[] args) throws Exception {
        URL url = URI.create("https://www.google.com").toURL();
        URLConnection connection = url.openConnection();
        String value = connection.getHeaderField("Content-Type");
        System.out.println("Content-Type: " + value);
    }
}