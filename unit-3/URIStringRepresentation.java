import java.net.URI;
import java.net.URISyntaxException;

public class URIStringRepresentation {
    public static void main(String[] args) throws URISyntaxException{
        URI uri1 = new URI("https://www.youtube.com/");
        URI uri2 = new URI("https://classroom.google.com/u/2/c/ODc2OTkxMTU1ODYw/a/ODczMjQ2OTE2OTcy/details");

        // String representation
        System.out.println("String: "+ uri1.toString());

        // ASCII representation
        System.out.println("ASCII: "+ uri2.toASCIIString());
    }
}
