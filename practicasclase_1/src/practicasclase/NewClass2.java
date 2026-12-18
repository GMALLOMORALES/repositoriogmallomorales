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
public class NewClass2 {
    
    public static String aMayus(String texto){
        int longitud = texto.length();
        char letra;
        String resultado = "";
        for (int i = 0; i <= texto.length(); i++) {
            letra = texto.charAt(i);
            if((int)texto.charAt(i) >=97 && (int)texto.charAt(i) <= 122 ){
                letra =+  32;
            }
            resultado = resultado + letra;
                
            
            
        } return resultado;
        
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean estadovalido = false;
        System.out.println("Estados posibles: ");
        EstadoPedido estadoActual = EstadoPedido.PENDIENTE;
        for (EstadoPedido x: EstadoPedido.values()) {
            System.out.println("- "+ x);
            
        }
          do{try{
        System.out.println("Introduzca un nuevo estado: ");
      
        String nuevoestado = sc.nextLine().trim().toUpperCase(); 
        estadoActual = EstadoPedido.valueOf(nuevoestado);
        estadovalido = true;
        }catch(IllegalArgumentException ex){
              System.out.println("Ese estado no es válido, introduzca otro");
            
        }}while(!estadovalido);
    }
    
}
