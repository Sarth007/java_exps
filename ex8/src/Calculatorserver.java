
   import java.rmi.RemoteException; 
import java.rmi.registry.LocateRegistry; 
import java.rmi.registry.Registry; 
public class Calculatorserver { 
public static void main(String[] args) { 
try { 
// Create an instance of the remote object 
Calculator calculator = new CalculatorImpl(); 
// Get a reference to the RMI registry 
Registry registry = LocateRegistry.createRegistry(1099); 
// Bind the remote object to the registry 
registry.rebind("Calculator", calculator); 
System.out.println("CalculatorServer ready."); 
} catch (RemoteException e) { 
System.err.println("CalculatorServer exception:"); 
} 
} 
} 
