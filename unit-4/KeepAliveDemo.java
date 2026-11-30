
public class KeepAliveDemo {
    public static void main(String[] args){
        //1. keepAlive
        // System.setProperty("http.keepAlive", "true");
        // System.out.println("HTTP Keep Alive configured.");

        //2. http.maxConnections
        System.setProperty("http.keepAlive", "true");
        System.setProperty("http.maxConnections", "5");

        System.out.println("HTTP Keep Alive configured.");
    }
}
