/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char volver;

        do {
            
            for (int x = 0; x < 30; x++) {
                System.out.println();
            }

           
            System.out.println("Encuentre el factorial de un número del 0 al 12,");
            System.out.println("si lo supera, el factorial es infinito.");

            int factorial = 1;
            int cant = 0;

           
            System.out.print("\nIngrese el número factorial: ");
            cant = sc.nextInt();

            
            if (cant <= 12) {
                for (int i = 1; i <= cant; i++) {
                    factorial *= i;
                }
                // Salida
                System.out.println("\nEl factorial de " + cant + " es: " + factorial);
            } else {
                System.out.println("\nEl factorial es infinito");
            }

            
            System.out.print("\nPara repetir digite < s >, para salir cualquier tecla: ");
            volver = sc.next().charAt(0);

        } while (volver == 's' || volver == 'S');

        sc.close();
    }
}
