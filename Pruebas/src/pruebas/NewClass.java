/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebas;

import java.util.Scanner;

/**
 *
 * @author Guillermo
 */
public class NewClass {
    public static int factorial(int num){
        int factorial = num;
        for (int i = num-1; i > 1; i--) {
            factorial = factorial * i;
         
            
            
        }return factorial;
            
            
        }
    
    public static int combinacion(int n, int r){
      int combinacion = factorial(n)/(factorial(n-r)*factorial(r));
      return combinacion;
        
        
    }
        
    
    
    public static void main(String[] args) {
        
        System.out.println("Numeros para combinacions");
        System.out.println("Numero 1");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println("Numero 2");
        int num2 = sc.nextInt();
        System.out.println(factorial(num));
        System.out.println(factorial(num2));
        System.out.println(combinacion(num,num2));
    }
    
}
