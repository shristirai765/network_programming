import java.net.InetAddress;

public class FactoryMethodExample {
    public static void main(String[] args){
        try{
            // getlocal host
            InetAddress local = InetAddress.getLocalHost();
            System.out.println("Local Host:"+ local);

            // Get address of a named host
            InetAddress named = InetAddress.getByName("www.google.com");
            System.out.println("Named Host: "+ named);

            // Get all addresses of a host
            InetAddress[] all = InetAddress.getAllByName("www.google.com");
            for(InetAddress address: all){
                System.out.println("All Addresses :" + address);
            }

            // Create address from Ip bytes
            byte[] ip = {127,0,0,1};

            InetAddress address = InetAddress.getByAddress(ip);
            System.out.println("IP Address: "+ address);
            
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
