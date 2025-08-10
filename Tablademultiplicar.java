/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Scanner;

public class Tablademultiplicar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String volver;

        do {
            
            System.out.println("\nDiseñe un algoritmo que muestre en pantalla la tabla de "
                    + "multiplicar del número indicado por el usuario (del 1 al 10)\n");

            int tabla;
            System.out.print("Digite la tabla de multiplicar que desea visualizar: ");
            tabla = sc.nextInt();

            // Mostrar tabla del 1 al 10
            for (int i = 1; i <= 10; i++) {
                int res = i * tabla;
                System.out.println(tabla + " X " + i + " = " + res);
            }

            
            System.out.print("\nPara repetir digite < s >, para salir cualquier otra tecla: ");
            volver = sc.next();

        } while (volver.equalsIgnoreCase("s"));

        sc.close();
    }
}