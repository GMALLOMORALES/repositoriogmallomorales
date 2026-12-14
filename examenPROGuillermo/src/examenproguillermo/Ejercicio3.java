/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examenproguillermo;

/**
 *
 * @author Guillermo
 */
public class Ejercicio3 {
    public static int cuadradoSumaMenosSumaCuadrados(int numero){
        
        long num = (long)(numero);
        long suma = 0;
        for (int i = 1; i <= num; i++) {
            suma = suma + i;
            
        }
        long suma1 = suma * suma;
        
        long sumapotencia = 0;
        for (int i = 1; i <= num; i++) {
            
            sumapotencia = sumapotencia + (i*i);
            
        }
        long resultado = suma1 - sumapotencia;
        int resultadofinal = (int)(resultado);
        return resultadofinal;
        
    }
    
    public static void main(String[] args) {
        
        int num= 10;
        
        long resultado = cuadradoSumaMenosSumaCuadrados(num);
System.out.println("el resultado es: " + resultado); // debe dar 2640
num= 4;
resultado = cuadradoSumaMenosSumaCuadrados(num);
System.out.println("el resultado es: " + resultado); // debe dar 7
        
        
        
    }
    
}
