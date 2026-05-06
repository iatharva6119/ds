import java.rmi.*;
import java.rmi.server.*;

public class addserverImpl extends UnicastRemoteObject implements addserverIntf {
    public addserverImpl() throws RemoteException{}

    public double add(double num1,double num2) throws RemoteException{
        return num1 + num2;
    }
}
