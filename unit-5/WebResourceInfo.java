import java.net.*;
import java.util.Date;

public class WebResourceInfo {
    public static void main(String[] args) {
        try {
            URL url = URI.create("https://www.google.com").toURL();

            URLConnection con = url.openConnection();

            System.out.println("Content Type: " +
                    con.getContentType());

            System.out.println("Content Length: " +
                    con.getContentLength());

            System.out.println("Date: " +
                    new Date(con.getDate()));

            System.out.println("Last Modified: " +
                    new Date(con.getLastModified()));

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
