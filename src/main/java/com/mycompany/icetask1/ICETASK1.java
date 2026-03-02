/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.icetask1;
import java.util.Scanner;
/**
 *
 * @author maist
 */
public class ICETASK1 {
    
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Enter you name: ");
        String name = scanner.nextLine();
        
    System.out.print("Enter you Surname: ");
        String Surname = scanner.nextLine();
        
    System.out.print("Enter a number: ");
        int number1 = scanner.nextInt();
        
    System.out.print("Enter another number: ");
        int number2 = scanner.nextInt();  
        
    System.out.println("Hello " + name + " " + Surname);
    
    int sum = number1 + number2;
    
    System.out.println("The sum of the 2 numbers are " + sum );
    
    scanner.close();
    }
}
