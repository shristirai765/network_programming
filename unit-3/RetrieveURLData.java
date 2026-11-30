import java.net.URL;
import java.net.URI;
import java.net.URLConnection;
import java.net.Proxy;
import java.net.InetSocketAddress;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class RetrieveURLData {
    public static void main(String[] args) {
        try {
            URL url = URI.create("https://nss.edu.np/").toURL();
            // 1. openStream()
            System.out.println("1. Using openStream():");
            BufferedReader reader = new BufferedReader(
                new InputStreamReader(url.openStream())
            );
            String line;
            int count = 0;
            while ((line = reader.readLine()) != null && count < 5) {
            System.out.println(line);
            count++;
            }
            reader.close();

            // 2. openConnection()
            System.out.println("\n2. Using openConnection():");
            URLConnection connection = url.openConnection();


            System.out.println("Content Type: "+ connection.getContentType());

            // 3. openConnection(Proxy)
            System.out.println("\n3. Using openConnection(Proxy):");
            Proxy proxy = new Proxy(
                Proxy.Type.HTTP,
                new InetSocketAddress("127.0.0.1", 8080)
            );
            URLConnection proxyConnection =url.openConnection(proxy);
            System.out.println("Proxy connection created.");

            // 4. getContent()
            System.out.println("\n4. Using getContent():");
            Object content = url.getContent();
            if (content != null) {
                System.out.println("Content class: " + content.getClass().getName());
            }

            // 5. getContent(Class<?>[] classes)
            System.out.println("\n5. Using getContent(Class<?>[] classes):");
            Class<?>[] classes = {
                String.class,
                byte[].class
            };
            Object selectedContent = url.getContent(classes);
            if (selectedContent != null) {
                System.out.println("Returned class: "+ selectedContent.getClass().getName());
            } else {
                System.out.println("No supported content representation found.");
            }
        }catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}