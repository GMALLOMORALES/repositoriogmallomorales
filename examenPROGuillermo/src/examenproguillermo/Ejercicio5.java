/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenproguillermo;

/**
 *
 * @author Guillermo
 */
public class Ejercicio5 {
    
    public static void main(String[] args) {
        
        String array[] = {"AsCopas","2Copas","3Copas","4Copas","5Copas","6Copas","7Copas","SotaCopas","CaballoCopas","ReyCopas"};
      
        for (int i = 0; i <= 9; i++) {
            System.out.println("Iteracion " + (i+1));
            for (int j = 0; j < 10; j++) {
                String aux;
                int aleatorio = (int)(Math.random()*10);
                int aleatorio2 = (int)(Math.random()*10);
                aux = array[aleatorio];
                array[aleatorio] = array[aleatorio2];
                array[aleatorio2] = aux;
               
                
                
                
            }  System.out.println(array[i]);
            ;
            
        }
    }
    
}
