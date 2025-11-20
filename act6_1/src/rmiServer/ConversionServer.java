package rmiServer;  

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import rmiService.ConversionImpl;  

public class ConversionServer {
    public static void main(String[] args) {
        try {
            Registry reg = LocateRegistry.createRegistry(1099);
            System.out.println("RMI Registry démarré sur le port 1099...");
            ConversionImpl obj = new ConversionImpl();
            reg.rebind("serviceConversion", obj);
            System.out.println("Service publié: serviceConversion");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
