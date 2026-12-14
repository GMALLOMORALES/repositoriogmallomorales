/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package unidad3;

import java.util.Scanner;

/**
 *
 * @author Guillermo
 */
public class P20 {

    public static void main(String[] args) {
        int numero = 0;
        boolean tengoNumeroValido = false;
        int division = 0;
        do {
            try {
                System.out.println("Introducir un número: ");
                Scanner sc = new Scanner(System.in);
                numero = sc.nextInt();
                division = 5 / numero;
                tengoNumeroValido = true;
            } catch (Exception ex) {
                System.out.println("Se debe introducir un número válido");
                tengoNumeroValido = false;
            }
        } while (!tengoNumeroValido);
        System.out.println("El número introducido es: " + numero
                + " y la división de 5/" + numero + " da: " + division);
        //ntroducir un n�mero: 
        //0
        //Se debe introducir un n�mero v�lido
        //Es lógico debido a que no se puede dividir un número entre 0
    }

}
