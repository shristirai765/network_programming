
package RMI.Triangle_Area_RMI;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Triangle extends Remote {
    double area(double base, double height) throws RemoteException;
} 