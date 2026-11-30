import java.net.URI;

public class ConstructingURI {
    public static void main(String[] args){
        try{
            URI uri= new URI("https://classroom.google.com/u/2/c/ODc2OTkxMTU1ODYw/m/ODg2MDc1MTM0MjEx/details");

            System.out.println("URI: "+ uri);
            System.out.println("Scheme: "+ uri.getScheme());
            System.out.println("Authority: "+ uri.getAuthority());
            System.out.println("Host: "+ uri.getHost());
            System.out.println("Port: "+ uri.getPort());
            System.out.println("Path: "+ uri.getPath());
            System.out.println("Query: "+ uri.getQuery());
            System.out.println("Fragment: "+ uri.getFragment());
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
