/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicasclase;

import java.util.Scanner;

/**
 *
 * @author Guillermo
 */
public class Practica {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Cuantas notas vas a introducir");
        int dimension = sc.nextInt();
        int array[] = new int[dimension];
        int suma = 0;
        for (int i = 0; i <= dimension-1; i++) {
            System.out.println("Introduzca la nota nº " + (i+1) + ":");
            array[i] = sc.nextInt();
            suma = suma + array[i];
            
            
        }
        double media = suma/dimension;
        for (int i = 0; i <= dimension-1; i++) {
            System.out.println("Nota nº" + (i+1) + ":" + array[i]);
            
        }
        System.out.println("La media es: " + media );
        
           
            
        }
       
             
         }
        
    

