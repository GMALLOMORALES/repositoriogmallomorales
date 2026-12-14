/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicasclase;

import java.util.Scanner;

/**
 *
 * @author alumno
 */
public class TextoPalindromo {
    public static String palindromo(String texto){
      int longitud = texto.length();
      texto = texto.toLowerCase();
      String textoinvertido = "";
      String resultado = "";
        for (int i = longitud-1; i >= 0; i--) {
            char letra = texto.charAt(i);
            textoinvertido = textoinvertido + String.valueOf(letra);
            
        }
        if(texto.equals(textoinvertido)){
          resultado = resultado + texto + " es palindromo";  
          
            
        }else{
              resultado = resultado + texto + " no es palindromo";
        }return resultado;
      
        
    }
    
    public static void main(String[] args) {
        System.out.println("Dame un texto para comprobar si es un palindromo");
        Scanner sc = new Scanner(System.in);
        String texto = sc.nextLine();
        System.out.println(palindromo(texto));
        
        
        
        
        
        
    }
}
