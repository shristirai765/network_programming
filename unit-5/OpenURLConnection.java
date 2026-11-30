import java.net.*;

public class OpenURLConnection{
    public static void main(String args[]) throws Exception{
        try{
            URI uri = URI.create("https://www.tpointtech.com/java-networking");
            URL u = uri.toURL();
            URLConnection c = u.openConnection();
            System.out.println("Content Type: " + c.getContentType());
        } catch (IllegalArgumentException e) {
            System.err.println("Invalid URL: " + e.getMessage());
        }
    }

}