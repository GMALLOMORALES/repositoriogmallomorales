/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapplication9;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */

public class excepcionpersonalizada2 {
    
    public static void vernumero(int numero) throws excepcionpersonalizada{
    if(numero<5){
        throw new excepcionpersonalizada("El número es menor que cinco");
    }
}
    
    public static void main(String[] args) {
        System.out.println("Dame un numero");
       Scanner sc = new Scanner(System.in);
       try{
        int num = sc.nextInt();
        vernumero(num);
       }catch(excepcionpersonalizada e){
           System.out.println(e);
       }
        
        
    }
    
}
