/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

/**
 *
 * @author Asus
 */

 import java.rmi.Remote;
import java.rmi.RemoteException;
public interface PalindromeChecker extends Remote {
public boolean checkPalindrome(String s) throws RemoteException;
}
   

