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
public class SumaPares {
    public static int sumaPares(int[] numeros){
        int suma = 0;
      
        for (int i = 0; i <= numeros.length-1; i++) {
            if(numeros[i]%2==0){
                suma = suma + numeros[i];
               
               
                
                
            }
           
                
            
        }return suma;
        
        
    }
    public static void main(String[] args) {
        String entrada;
        System.out.println("Cuantos numeros vas a introducir");
        Scanner sc = new Scanner(System.in);
        int cantidad = sc.nextInt();sc.nextLine();
        int array[] = new int[cantidad];
        for (int i = 0; i <= cantidad-1; i++) {
            System.out.println("Dame el número " + (i+1));    
            entrada = sc.nextLine();
             if(entrada.isEmpty()){
                    array[i]=0;
                
                    
                }else{
                    array[i]=Integer.parseInt(entrada);
                }
            
        }
        System.out.println("La suma de pares es: " + sumaPares(array));
        
    }
    
}
