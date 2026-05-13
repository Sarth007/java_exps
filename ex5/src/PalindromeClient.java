
import java.rmi.NotBoundException;
import java.rmi.registry.Registry;
import java.rmi.registry.LocateRegistry;
import java.rmi.RemoteException;
public class PalindromeClient {
public static void main(String[] args)throws RemoteException{

PalindromeClient C=new PalindromeClient();
C.connectRemote();
}
public void connectRemote()throws RemoteException
{
try
{
Registry registry = LocateRegistry.getRegistry("localhost",9999);
PalindromeChecker checker = (PalindromeChecker)
registry.lookup("PalindromeChecker");
// test some strings
String[] strings = {"rAcecar", "hello", "A man a plan a canal Panama", "12321"};
for (String s : strings) {
System.out.println(s + " is " + (checker.checkPalindrome(s) ? "" : "not ") + "a palindrome.");
}
} catch (NotBoundException | RemoteException e) {
System.err.println("PalindromeChecker client exception: " + e.toString());
}
}
}
 

