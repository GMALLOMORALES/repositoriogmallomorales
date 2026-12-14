/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenproguillermo;

import java.util.Scanner;

/**
 *
 * @author Guillermo
 */
public class Ejercicio2 {
    
    public static void main(String[] args) {
        
         System.out.println("dame tu edad");
         Scanner sc = new Scanner(System.in);
        int edad = sc.nextInt();sc.nextLine();
        
        System.out.println("dame tu nombre");
        
        String nombre = sc.nextLine();
       
        if(edad<18){
            System.out.println(nombre + " es menor de edad");
        }else if(edad>=18 && edad<=66){
            System.out.println(nombre + " es mayor de edad");
        }else{
            System.out.println(nombre + " tiene edad de estar jubilado");
        }
        
    }
    
}
