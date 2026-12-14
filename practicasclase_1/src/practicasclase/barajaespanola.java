/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicasclase;

/**
 *
 * @author Guillermo
 */
public class barajaespanola {
    
    
    public static void main(String[] args) {
        String primero[] = {"1 ","2 ","3 ","4 ","5 ","6 ","7 ","sota ","caballo ","rey "};
        String segundo[] = {"oros ","copas ","bastos ","espadas "};
        int aleatorio1 = (int)(Math.random()*9+1);
        int aleatorio2 = (int)(Math.random()*3+1);
        System.out.println(primero[aleatorio1] + segundo[aleatorio2]);
        
        
        
    }
}
