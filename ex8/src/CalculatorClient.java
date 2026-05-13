import java.rmi.NotBoundException; 
import java.rmi.RemoteException; 
import java.rmi.registry.LocateRegistry; 
import java.rmi.registry.Registry; 
public class CalculatorClient { 
public static void main(String[] args) { 
try { 
// Get a reference to the RMI registry 
Registry registry = 
LocateRegistry.getRegistry("localhost"); 
// Look up the remote object from the registry 
Calculator calculator = (Calculator) 
registry.lookup("Calculator"); 
// Invoke the methods on the remote object 
int result = calculator.add(1, 2); 
System.out.println("1 + 2 = " + result); 
result = calculator.subtract(5, 3); 
System.out.println("5 - 3 = " + result); 
} catch (NotBoundException | RemoteException e) { 
System.err.println("CalculatorClient exception:"); 
} 
} 
}    

