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
public class Palindromo {
    public static String(String texto){
        
        String textoinvertido = "";
        int longitud = texto.length();
        for(int i=longitud-1;i>=0;i--){
            char letra = texto.charAt(i);
            textoinvertido = textoinvertido + String.valueOf(letra);
            
            
       } return textoinvertido; 
        
        
    }
    
    public static void main(String[] args) {
        System.out.println("Dame un texto para indicar si es palindromo");
        Scanner sc = new Scanner(System.in);
        String textoaanalizar = sc.nextLine();
        String texto = textoaanalizar.toLowerCase();
        String textoinvertido = "";
        int longitud = texto.length();
        for(int i=longitud-1;i>=0;i--){
            char letra = texto.charAt(i);
            textoinvertido = textoinvertido + String.valueOf(letra);
            
            
        }
        if(textoinvertido.equals(texto)){
            System.out.println(texto + " es palindromo ");
        }else{
            System.out.println(texto +  " no es palindromo ");
        }
        
        
        
    }
    
}
