package rmiClient;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import rmiService.IConversion;

public class ConversionClient {
    public static void main(String[] args) {
        try {
            Registry reg = LocateRegistry.getRegistry("localhost", 1099);
            IConversion conversion = (IConversion) reg.lookup("serviceConversion");
            
            
            double resultat = conversion.convertirMontant(500);
            System.out.println( " converti 500 euros = " + resultat + "dinars");
            
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}