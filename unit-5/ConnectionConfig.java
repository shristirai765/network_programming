import java.net.*;

public  class ConnectionConfig{
    public static void main(String[] args) throws Exception{
        URL url = URI.create("https://httpbin.org/get").toURL();

        URLConnection con = url.openConnection();

        // Configure connection
        con.setAllowUserInteraction(false);
        con.setDoInput(true);
        con.setDoOutput(false);
        con.setUseCaches(true);

        // Timeout values in milliseconds
        con.setConnectTimeout(5000);
        con.setReadTimeout(5000);

        // Establish connection
        con.connect();

        System.out.println("URL: "+ con.getURL());
        System.out.println("Connected successfully");
        System.out.println("Input enabled: "+ con.getDoInput());
        System.out.println("Output enabled: "+ con.getDoOutput());
        System.out.println("Use cache: "+ con.getUseCaches());
    }
}