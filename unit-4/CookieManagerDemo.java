import java.net.CookieManager;
import java.net.CookieStore;
import java.net.HttpCookie;
import java.net.URI;
import java.util.List;

public class CookieManagerDemo {
    public static void main(String[] args){
        // Create CookieManager
        CookieManager cm= new CookieManager();

        // Get CookieStore
        CookieStore cs = cm.getCookieStore();

        // Create cookies
        HttpCookie c1 = new HttpCookie("user1", "1");
        HttpCookie c2 = new HttpCookie("user2", "2");
        HttpCookie c3 = new HttpCookie("user3", "3");

        // create uris
        URI uri1 = URI.create("http://spm.com.np");
        URI uri2 = URI.create("http://spm1.com.np");

        // Add cookies to CookieStore
        cs.add(uri1, c1);
        cs.add(uri2, c2);
        cs.add(null, c3);

        // Display stored cookies
        List<HttpCookie> cookies = cs.getCookies();
        System.out.println("Cookies in store:"+ cookies);

        // Remove one cookie
        cs.remove(uri1, c1);

        List<HttpCookie> remaining = cs.getCookies();
        System.out.println("Remaining cookies: " + remaining);

        // Remove all cookies
        cs.removeAll();
        
        List<HttpCookie> empty = cs.getCookies();
        System.out.println("After removeAll(): " + empty);
    }
}
