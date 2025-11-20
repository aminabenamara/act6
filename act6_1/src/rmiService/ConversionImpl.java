package rmiService;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;

public class ConversionImpl extends UnicastRemoteObject implements IConversion {
    public ConversionImpl() throws RemoteException {
        super();
    }
    
    @Override
    public double convertirMontant(double mt) throws RemoteException {
        return mt * 3.4;
    }
}