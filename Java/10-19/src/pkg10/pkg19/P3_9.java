/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pkg10.pkg19;

import java.util.Scanner;

/**
 *
 * @author Guillermo
 */
public class P3_9 {
    public static void main(String[] args) {
        int array[] = new int[10];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i <= 9; i++) {
            System.out.println("Dame numero" + (i+1) + " :");
            array[i] = sc.nextInt();
            
        }
        for (int i = 0; i <= 9; i++) {
            System.out.println("Numero " + (i+1) + ":" + array[i]);
            
            
        }
    }
    
}
