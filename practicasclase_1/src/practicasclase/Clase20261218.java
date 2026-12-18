/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Enum.java to edit this template
 */
package practicasclase;

import java.util.Scanner;

/**
 *
 * @author Guillermo
 */
public class Clase20261218 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
// 1. Nuestro único pedido empieza siempre en estado PENDIENTE
        EstadoPedido estadoActual = EstadoPedido.PENDIENTE;
        System.out.println("Estados posibles: ");
        for (EstadoPedido ep : EstadoPedido.values()) {
            System.out.println(" - " + ep);
        }
        System.out.println(" Introduce un nuevo estado: ");
        String entrada = sc.nextLine().trim().toUpperCase();
        EstadoPedido nuevoEstado = null;
        try {
            nuevoEstado = EstadoPedido.valueOf(entrada);
        } catch (IllegalArgumentException ex) {
            System.out.println("no es es valor válido de ENUM");
        }
        if (nuevoEstado != null) {
            estadoActual = nuevoEstado;
        }
        System.out.println("El estado actual es: " + estadoActual);
    }
}
