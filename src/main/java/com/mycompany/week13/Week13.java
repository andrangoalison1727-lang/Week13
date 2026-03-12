/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.week13;
import java.util.Scanner;
/**
 *
 * @author HP
 */
public class Week13 {
  // Comprobación de edad para conducir
   public static boolean esMayorEdad(int edadUsuario, int edadMinima) {
   return edadUsuario >= edadMinima;
   }
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int edadMinima = 18;
        System.out.print("Ingrese su edad: ");
        int edadUsuario = scanner.nextInt();
        boolean verificacion = esMayorEdad(edadUsuario, edadMinima);
        System.out.println("¿Tiene edad para conducir? " + verificacion );
         
        scanner.close();
        
    }
}
