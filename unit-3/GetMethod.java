import java.net.*;

public class GetMethod {
    public static void main(String[] args){
        try{
            URL url = URI.create("https://www.youtube.com/").toURL();
            URLConnection connection = url.openConnection();

            connection.connect();

            System.out.println("GET request sent successfully");
        }catch(Exception e){
            System.out.println("Error:"+ e.getMessage());
        }
    }
}
