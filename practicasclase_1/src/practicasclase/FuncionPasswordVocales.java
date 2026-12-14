/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicasclase;

/**
 *
 * @author Guillermo
 */
public class FuncionPasswordVocales {
    
    public static String PasswordVocales(String password){
    String vocales[] = {"a","e","i","o","u","A","E","I","O","U"};
    String contrasena = "";
        for (int i = 0; i <= 2; i++) {
            int eleccion = (int)(Math.random()*vocales.length);
            contrasena = contrasena + vocales[eleccion];
            
        } return contrasena;
        
    }
    
    public static void main(String[] args) {
        
        String nuevo = "";
        System.out.println(PasswordVocales(nuevo));
        
        
    }
    
}
