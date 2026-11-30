import java.net.URI;

public class URIResolveExample {
    public static void main(String[] args){
        try{
            URI base = new URI("https://classroom.google.com/u/2/c/ODc2OTkxMTU1ODYw/m/ODg2MDc1MTM0MjEx/details");
            URI relative = new URI("/details");
            URI result = base.resolve(relative);
            System.out.println("Base URI :"+ base);
            System.out.println("Relative URI :"+ relative);
            System.out.println("Resolved URI :"+ result);
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}
