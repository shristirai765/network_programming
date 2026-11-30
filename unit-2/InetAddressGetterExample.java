import java.net.*;

public class InetAddressGetterExample{
    public static void main(String[] args){
        try{
            // creating InetAddress object
            InetAddress address = InetAddress.getByName("www.google.com");

            // 1. getHostName()
            System.out.println("Host Name: " + address);

            // 2. getHostAddress()
            System.out.println("Ip Name: " + address.getHostAddress());

            // 2. getCanonicalHostName()
            System.out.println("Canonical Host Name: " + address.getCanonicalHostName());

            // 3. getAddress()
            System.out.println("Ip Address as Byte Array: " + java.util.Arrays.toString(address.getAddress()));
        }catch(Exception e){
            System.out.println("Error: "+ e);
        }
    }
}