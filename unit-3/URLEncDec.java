import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

public class URLEncDec {
    public static void main(String[] args){
        // Original text
        String original = "Java & Web Programming";

        // URL Encoding
        String encoded = URLEncoder.encode(original, StandardCharsets.UTF_8);

        // URL Decoding
        String decoded = URLDecoder.decode(encoded, StandardCharsets.UTF_8);

        // Display results
        System.out.println("Original:"+ original);
        System.out.println("Encoded:"+ encoded);
        System.out.println("Decoded:" + decoded);
    }
}
