/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenproguillermo;

/**
 *
 * @author Guillermo
 */
public class Ejercicio4 {
    
    public static String crearClave(int size){
        String password = "";
        boolean minus = false;
        boolean mayus = false;
        boolean num = false;
        
       while(password.length()!=size){
        while(minus == false || mayus == false || num == false){
              int aleatorio = (int)(Math.random()*255+1);
              
              if(aleatorio>=97&&aleatorio<=122){
                   password += (char)aleatorio;                 
                  minus = true;
              }else if(aleatorio<=90 && aleatorio>=65){
                   password += (char)aleatorio;
                  mayus = true;
              }else if(aleatorio>=48 && aleatorio<=57){
                   password += (char)aleatorio;
                  num = true;
              }//password.length()!=size
          
            }if(password.length()!=size){
                password="";
            }  
        }return password;
        
        
      
        
    }
    
    public static void main(String[] args) {
        
        String pass = crearClave(5);
        System.out.println(pass); // nos mostrará una contraseña de tamaño 5
        
        
    }
}
