import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
public class PalindromeServer extends UnicastRemoteObject implements PalindromeChecker {
public PalindromeServer() throws RemoteException{
super();
}
public boolean checkPalindrome(String s) throws RemoteException {

// remove all non-alphanumeric characters and convert to lowercase
String cleanString = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
// check if the string is equal to its reverse
String reversedString = new StringBuilder(cleanString).reverse().toString();
return cleanString.equals(reversedString);
}
public static void main(String[] args) {
try {
// create and export the server object
// bind the object to an RMI registry
Registry registry = LocateRegistry.createRegistry(9999);
registry.rebind("PalindromeChecker", new PalindromeServer());
System.out.println("PalindromeChecker server ready.");
}
catch (RemoteException e) {
System.out.println("exception"+e);
}
}
}


