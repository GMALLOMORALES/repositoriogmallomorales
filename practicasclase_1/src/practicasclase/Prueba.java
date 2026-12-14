/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicasclase;
    import java.util.Arrays;
import java.util.Scanner;

/**
 *
 * @author Guillermo
 */
public class Prueba {



   public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántos números tendrá el array?: ");
        String tamanoTexto = sc.nextLine().trim();
        int tamano = tamanoTexto.isEmpty() ? 0 : Integer.parseInt(tamanoTexto);

        int[] numeros = new int[tamano];

        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Introduce el valor [" + i + "] (Enter para dejar en 0): ");
            String entrada = sc.nextLine().trim();

            if (!entrada.isEmpty()) {
                numeros[i] = Integer.parseInt(entrada);
            }
        }

        System.out.println("Array final: " + Arrays.toString(numeros));
        System.out.println("Suma de los pares: " + sumaPares(numeros));

        sc.close();
    }

    public static int sumaPares(int[] numeros) {
        if (numeros == null) {
            return 0;
        }

        int suma = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] % 2 == 0) {
                suma += numeros[i];
            }
        }
        return suma;
    }
}