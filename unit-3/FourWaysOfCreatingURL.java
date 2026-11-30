import java.net.URL;
import java.net.URI;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
class FourWaysOfCreatingURL {
    public static void main(String[] args) {
        try {
            // (a) String URL representation
            URL url1 = new URI("https://www.google.com/search?q=computer+engineer&client=gws-wiz").toURL();
            System.out.println("(a) String URL:");
            System.out.println(url1);

            // (b) Protocol, hostname and path
            URL url2 = new URI(
                "http",
                "www.google.com",
                "/contact/"
            ).toURL();
            System.out.println("\n(b) Protocol + Hostname + Path:");
            System.out.println(url2);

            // (c) Protocol, hostname, port and path
            URL url3 = new URI(
                "http",
                null,
                "www.google.com",
                8008,
                "/contact/",
                null,
                null
            ).toURL();
            System.out.println("\n(c) Protocol + Hostname + Port + Path:");
            System.out.println(url3);

            // (d) URL and relative string
            URL u1 = new URI(
                "http://www.ibiblio.org/javafaq/index.html"
            ).toURL();
            URL u2 = u1.toURI().resolve("mailinglists.html").toURL();
            System.out.println("\n(d) Base URL + Relative URL:");
            System.out.println("Base URL: " + u1);
            System.out.println("New URL : " + u2);
        }
        catch (MalformedURLException | URISyntaxException e) {
            System.out.println("Invalid URL: " + e.getMessage());
        }
    }
}