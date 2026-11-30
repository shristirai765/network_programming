import java.net.URI;
import java.net.URISyntaxException;

public class URICompareExample {
    public static void main(String[] args) throws URISyntaxException{
        URI uri1 = new URI("https://register.com.np/contact-us");
        URI uri2 = new URI("https://register.com.np/terms-and-conditions");

        int result = uri1.compareTo(uri2);

        if(result == 0){
            System.out.println("URIs are equal");
        }else if(result < 0){
            System.out.println("URI 1 comes before URI 2.");
        }else{
            System.out.println("URI 1 comes after URI 2.");
        }
    }
}
