/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Scanner;

public class Tablasdemultiplicar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String volver;

        do {
            
            for (int k = 0; k < 50; k++) {
                System.out.println();
            }

            
            System.out.println("Diseñe un algoritmo que imprima todas las tablas de multiplicar (1-10).");
            System.out.println();

            
            for (int i = 1; i <= 10; i++) {
                for (int j = 1; j <= 10; j++) {
                    int res = i * j;
                    System.out.println(i + " x " + j + " = " + res);
                }
                System.out.println();
            }

            
            System.out.println("Digite <s> para repetir. Para salir, cualquier tecla:");
            volver = sc.nextLine();

        } while (volver.equalsIgnoreCase("s"));

        sc.close();
    }
}