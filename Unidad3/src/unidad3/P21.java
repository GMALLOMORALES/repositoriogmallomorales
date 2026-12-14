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
public class P21 {

    public static void main(String[] args) {
         boolean numerovalido = false;
             Scanner sc = new Scanner(System.in);
        while (numerovalido == false) {
            try {
        System.out.println("Dame primer numero");
       
    
   
                int num = sc.nextInt();
                numerovalido = true;
                if (num < 1 || num > 100) {
                    num = 0;
                    int comprobar = 1 / num;

                }
            } catch (ArithmeticException ex) {
                System.out.println("El primer número debe estar entre 1 a 100");
              int num = 0;
            
                if(num>=1&&num<=100){
                    numerovalido=true;
                }else if(num<1|num>100){
                numerovalido = false;
                }

            }}
        
        System.out.println("Dame el segundo numero");
        int num2 = sc.nextInt();
    }

}
