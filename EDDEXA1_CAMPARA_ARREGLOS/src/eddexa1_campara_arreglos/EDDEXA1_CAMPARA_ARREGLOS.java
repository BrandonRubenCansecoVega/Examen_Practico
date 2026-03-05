/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eddexa1_campara_arreglos;

import java.util.Scanner;

/**
 *
 * @author bisonte
 */
public class EDDEXA1_CAMPARA_ARREGLOS {
     
       public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        int[] Comp1;
        int[] Comp2;
           System.out.println("Ingresa el primer dato: ");
           int prim = input.nextInt();
           input.nextLine();
           Comp1 = new int[prim];
           System.out.println("Ingresa el segundo dato: ");
           int segu = input.nextInt();
           input.nextLine();
           Comp2 = new int[segu];
           System.out.println("Los arreglos son: " + comp(prim,segu));
    }
    public static int comp(int falso, int verdad){
        if(falso == verdad){
            return verdad;
        }
       
         return falso;
    }
}
