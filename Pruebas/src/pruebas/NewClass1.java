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
public class NewClass1 {
       public static String aMayus(String texto){
    
        char letra;
        String resultado = "";
        int valorascii;
        for (int i = 0; i <= texto.length()-1; i++) {
            valorascii = 00;
            letra = texto.charAt(i);
            if((int)texto.charAt(i) >=97 && (int)texto.charAt(i) <= 122 ){
                valorascii = (int)letra - 32;
                 resultado = resultado  + (char)valorascii;
            }else{
                resultado = resultado + letra;
            }
           
                
            
            
        } 
       String resultadofinal = "" + resultado;
        return resultadofinal;
        
    }
       public static void main(String[] args) {
        
        
           Scanner sc = new Scanner(System.in);
           String texto = sc.nextLine();
           
           System.out.println(aMayus(texto));
    }
    
    
}
