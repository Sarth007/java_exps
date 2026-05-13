import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Scanner;

public class InetAddressReverse {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter IP Address:");
        String ipInput = sc.next();

        try {
            InetAddress ip = InetAddress.getByName(ipInput);

            System.out.println("Host Name is: " + ip.getHostName());
        } 
        catch (UnknownHostException e) {
            System.out.println("Invalid IP Address: " + e.getMessage());
        }

        sc.close();
    }
}
   

