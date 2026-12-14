/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Guillermo
 */
public class P3_9 {
    
    public static void main(String[] args) {
        int array[] = new int[10];
        int iteracion = 0;
        int canmin = 99;
        int canmax = 0;
        
        while(iteracion <= 9){
            int numero = (int)(Math.random()*99)+1;
            if(numero % 2==0){
                if (numero<canmin){
                    canmin = numero;
                    
                }else if(numero>canmax){
                    canmax = numero;
                    
                }
                array[iteracion] = numero;
                iteracion++;
            }
          
            }  for (int i = 0; i <= 9; i++) {
                System.out.println("Numero " + (i+1) + ":" + array[i]);
           
           
            
        }     System.out.println("Numero maximo: " + canmax);
                System.out.println("Numero minimo:" + canmin);
                
        
        
    }
    
}
