import java.net.*;

public class HeaderExample {
    public static void main(String[] args) throws Exception {
        URL url = URI.create("https://www.google.com").toURL();
        URLConnection connection = url.openConnection();
        System.out.println("Content Type: "+ connection.getContentType());
        System.out.println("Content Length: "+ connection.getContentLength());
        System.out.println("Date: "+ connection.getDate());
        System.out.println("Last Modified: "+ connection.getLastModified());
    }
}