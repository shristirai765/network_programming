package RMI.Triangle_Area_RMI;

import java.rmi.Naming;

public class Server {
    public static void main(String[] args) {
        try {
            TriangleImpl obj = new TriangleImpl();
            Naming.rebind("Triangle", obj);
            System.out.println("Triangle RMI Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}