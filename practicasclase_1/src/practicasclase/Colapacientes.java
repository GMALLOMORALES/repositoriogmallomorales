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
public class Colapacientes {
    
    
    public static void main(String[] args) {
        String colaPacientes[] = new String[200];
        for (int i = 0; i <= colaPacientes.length; i++) {
        boolean terminarprograma = false;    
        while(!terminarprograma){
            System.out.println("Menú");
            System.out.println("1. apuntar persona en la cola");
            System.out.println("1. medico llama al siguiente en la cola");
            Scanner sc = new Scanner(System.in);
            int eleccion = sc.nextInt();
            switch(eleccion){
                case 1:
                    System.out.println("Escribe el nombre del paciente");
                    String nombre = sc.nextLine();
                    colaPacientes[i+1]=nombre;break;
             
                case 2:
                    System.out.println("Se ha llamado a: " + colaPacientes[i+1]);
            }
    }}
        
        
    }
}
