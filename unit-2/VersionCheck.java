import java.net.Inet4Address;
import java.net.Inet6Address;
// import java.util.Scanner;
import java.net.InetAddress;

public class VersionCheck {
    public static void main(String[] args){
        try{
            // Scanner sc = new Scanner(System.in);

            // System.out.println("Enter any Ip address:");
            // String ipAddress = sc.nextLine();
            InetAddress address = InetAddress.getByName("localhost");

            if(address instanceof Inet4Address){
                System.out.println("This is IPV4.");
            }else if( address instanceof Inet6Address){
                System.out.println("This is IPV6.");
            }
        }catch(Exception e){
            System.out.println(e);
        }
    }
}
