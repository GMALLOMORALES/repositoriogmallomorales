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
public class diasSemanaclase {
 
    
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       
        boolean diavalido = false;
        while(!diavalido){
            try{
                System.out.println("Dame un día de la semana");
                String enter = sc.nextLine().trim().toUpperCase();
               diasSemana dia = diasSemana.valueOf(enter);
               diavalido = true;
               switch(dia){
                   case SABADO: System.out.println("Ese día no tiene clase");break;
                   case DOMINGO: System.out.println("Ese día no tiene clase");break;
                   default:System.out.println("Ese día tiene clase");break;
               }
            }catch(IllegalArgumentException ex){
                System.out.println("Ese dia no existe");
                
            }
            
        }
        
        
    }
    
}
