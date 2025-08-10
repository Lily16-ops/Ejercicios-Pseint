/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Random;
import java.util.Scanner;

public class Baloto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rnd = new Random();
        char volver;

        do {
            // Limpia pantalla (no es exacto, solo simula)
            System.out.print("\033[H\033[2J");
            System.out.flush();

            // Objetivo del programa
            System.out.println("Diseñe un programa que genere 6 números aleatorios del 1 al 45,");
            System.out.println("sin repetirse y organizados de menor a mayor (Baloto).");
            System.out.println();

            // Espera de tecla
            System.out.print("Presione ENTER para hallar los números del baloto: ");
            sc.nextLine();

            // Arreglo para almacenar los números
            int[] numeros = new int[6];
            int aux;

            // Generar números aleatorios sin repetirse
            for (int i = 0; i < 6; i++) {
                int num;
                boolean repetido;
                do {
                    num = rnd.nextInt(45) + 1;
                    repetido = false;
                    for (int j = 0; j < i; j++) {
                        if (numeros[j] == num) {
                            repetido = true;
                            break;
                        }
                    }
                } while (repetido);
                numeros[i] = num;
            }

            // Ordenar números de menor a mayor (burbuja)
            for (int i = 0; i < numeros.length - 1; i++) {
                for (int j = 0; j < numeros.length - 1; j++) {
                    if (numeros[j] > numeros[j + 1]) {
                        aux = numeros[j];
                        numeros[j] = numeros[j + 1];
                        numeros[j + 1] = aux;
                    }
                }
            }

            // Mostrar números
            System.out.println("\nNúmeros del Baloto:");
            for (int num : numeros) {
                System.out.println(num);
            }

            // Preguntar si quiere repetir
            System.out.print("\nPara repetir digite <s>, para salir cualquier otra tecla: ");
            volver = sc.next().toLowerCase().charAt(0);
            sc.nextLine(); // limpiar buffer

        } while (volver == 's');

        sc.close();
    }
}
