import java.net.InetAddress;

class DisplayIpAndHost {
    public static void Main(string[] args){
        try{

            InetAddress localHost = InetAddress.getLocalHost();

            String hostName = localHost.getHostName();
            String ipAddress = localHost.getHostAddress();

            System.out.println("Host Name: " + hostName);
            System.out.println("IP Address: " + ipAddress);
        }catch(unknownHostException e){
            System.err.println("Could not determine local network information.");
            e.printStackTrace();
        }
    }
}