/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package eva2_23_compras;

import java.util.Scanner;

/**
 *
 * @author acer
 */
public class EVA2_23_COMPRAS {
       final static String Efectivo = "si";
       final static String Credito = "si";
    
    public static void main(String[] args) {
         String efe, cred;
         Scanner captu = new Scanner(System.in);
         
         System.out.println("control de p");
         System.out.println("ALSUPER");
         System.out.println("tiene efectivo: si/ no");
         efe = captu.nextLine();
         System.out.println("Tiene credito: si/no");
         cred = captu.nextLine();
         
         if (efe.equals(Efectivo) ||cred.equals(Credito)){
             System.out.println("puedes comprer!!");
         }else{
             System.out.println("no puedes comprar");
         }
         
         
        
    }
    
}
