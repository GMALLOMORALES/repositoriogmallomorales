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
public class NewClass{
public static void main(String[] args) {
String[] datos = {"10", "abc", "30", "40"};
int suma = 0;
for (String d : datos) {
int n = Integer.parseInt(d);
suma += n;
System.out.println("Procesado: " + d);
}
System.out.println("Suma total: " + suma);
}
}
