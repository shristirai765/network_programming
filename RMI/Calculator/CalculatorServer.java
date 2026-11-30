package RMI.Calculator;

import java.rmi.Naming;

public class CalculatorServer {

    public static void main(String[] args) {

        try {
            CalculatorImpl calculator = new CalculatorImpl();

            Naming.rebind("rmi://localhost/Calculator", calculator);

            System.out.println("Calculator RMI Server is running...");
        }
        catch (Exception e) {
            System.out.println("Server Error: " + e);
        }
    }
}