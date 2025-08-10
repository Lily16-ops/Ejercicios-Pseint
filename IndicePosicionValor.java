/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Random;
import java.util.Scanner;

public class IndicePosicionValor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        char volver;

        do {
            
            for (int j = 0; j < 20; j++) {
                System.out.println();
            }

            
            System.out.println("Diseñe un algoritmo que llene un vector de 10 posiciones con un ciclo for,");
            System.out.println("luego imprima con otro ciclo el vector mostrando el índice, la posición y el valor.\n");

            
            int[] vector = new int[10];
            for (int i = 0; i < vector.length; i++) {
                vector[i] = random.nextInt(100); 
            }

            
            for (int i = 0; i < vector.length; i++) {
                System.out.println("Índice: " + i + ". Posición: " + (i + 1) + ". Valor: " + vector[i]);
            }

            
            System.out.println();
            System.out.print("Para repetir digite <s>, para salir cualquier tecla: ");
            volver = sc.next().charAt(0);

        } while (volver == 's' || volver == 'S');

        sc.close();
    }
}
