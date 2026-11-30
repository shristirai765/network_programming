package RMI.Triangle_Area_RMI;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class TriangleImpl extends UnicastRemoteObject implements Triangle {
    public TriangleImpl() throws RemoteException { super(); }

    public double area(double base, double height) throws RemoteException {
        return 0.5 * base * height;
    }
}