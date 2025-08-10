/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Scanner;

public class Fibonacci {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char volver;

        do {
          
            for (int j = 0; j < 10; j++) {
                System.out.println();
            }

            
            System.out.println("Diseñe un programa que solicite la cantidad de números");
            System.out.println("que se desea ver de la serie de Fibonacci (sucesión de Fibonacci).");

            
            int anterior = 0;
            int posterior = 1;
            int acum;
            int cant;

            
            System.out.print("\nIngrese la cantidad de números de la serie Fibonacci: ");
            cant = sc.nextInt();

            
            System.out.println();
            for (int i = 0; i < cant; i++) {
                System.out.print(anterior + " ");
                acum = anterior + posterior;
                anterior = posterior;
                posterior = acum;
            }

            
            System.out.print("\n\nPara repetir digite <s>, para salir cualquier otra tecla: ");
            volver = sc.next().toLowerCase().charAt(0);

        } while (volver == 's');

        sc.close();
    }
}