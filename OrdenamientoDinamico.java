/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Random;
import java.util.Scanner;

public class OrdenamientoDinamico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        char volver;

        do {
            
            int[] vector = new int[10];

            
            for (int i = 0; i < 10; i++) {
                vector[i] = random.nextInt(100);
            }

            
            System.out.println("\n--- Valores generados ---");
            for (int i = 0; i < 10; i++) {
                System.out.println("Índice: " + i + ". Posición: " + (i + 1) + ". Valor: " + vector[i]);
            }

            
            System.out.print("\nPara repetir digite <s>, para salir cualquier tecla: ");
            volver = sc.next().toLowerCase().charAt(0);

        } while (volver == 's');

        sc.close();
    }
}
