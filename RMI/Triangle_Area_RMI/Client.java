package RMI.Triangle_Area_RMI;

import java.rmi.Naming;

public class Client {
    public static void main(String[] args) {
        try {
            Triangle t = (Triangle) Naming.lookup("Triangle");
            double result = t.area(10, 5);
            System.out.println("Area of Triangle = " + result);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}