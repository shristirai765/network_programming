import java.net.URL;
import java.net.URI;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
public class SplitURL {
    public static void main(String[] args) {
    try {
        // Creating a URL object
        URL url = new URI("https://www.youtube.com/watch?v=84Tq-eAJIk4&list=RD84Tq-eAJIk4&start_radio=1").toURL();
        // Display complete URL
        System.out.println("Complete URL : " + url);
        // Splitting URL into different pieces
        System.out.println("Protocol : " + url.getProtocol());
        System.out.println("Host : " + url.getHost());
        System.out.println("Port : " + url.getPort());
        System.out.println("Default Port : " + url.getDefaultPort());
        System.out.println("Path : " + url.getPath());
        System.out.println("File : " + url.getFile());
        System.out.println("Query : " + url.getQuery());
        System.out.println("Reference : " + url.getRef());
        System.out.println("Authority : " + url.getAuthority());
    }
    catch (MalformedURLException | URISyntaxException e) {
        System.out.println("Invalid URL: " + e.getMessage());
    }
    }
}