/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Scanner;

public class Ordenamiento {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char volver;

        do {
            // "Limpiar pantalla" (solo líneas vacías)
            for (int x = 0; x < 20; x++) {
                System.out.println();
            }

            System.out.println("Diseñe un programa que por teclado solicite tres números y,");
            System.out.println("según la decisión del usuario, los organice de forma ascendente o descendente.");

            // Entrada de datos
            System.out.print("\nDigite el valor del primer número: ");
            int num1 = sc.nextInt();
            System.out.print("Digite el valor del segundo número: ");
            int num2 = sc.nextInt();
            System.out.print("Digite el valor del tercer número: ");
            int num3 = sc.nextInt();

            // Ordenamiento simple (burbuja para 3 elementos)
            for (int i = 0; i < 2; i++) {
                if (num1 >= num2) {
                    int aux = num1;
                    num1 = num2;
                    num2 = aux;
                }
                if (num2 >= num3) {
                    int aux = num2;
                    num2 = num3;
                    num3 = aux;
                }
            }

            int menuEnt;
            do {
                // Menú de ordenamiento
                System.out.println("\n----- Ordenamiento -----");
                System.out.println("1. Ascendente");
                System.out.println("2. Descendente");
                System.out.print("Digite una opción del menú (1 o 2): ");

                String menu = sc.next(); // Leemos como texto
                if (menu.equals("1") || menu.equals("2")) {
                    menuEnt = Integer.parseInt(menu);

                    switch (menuEnt) {
                        case 1:
                            System.out.println("\n" + num1 + " - " + num2 + " - " + num3);
                            break;
                        case 2:
                            System.out.println("\n" + num3 + " - " + num2 + " - " + num1);
                            break;
                        default:
                            menuEnt = 0;
                    }
                } else {
                    menuEnt = 0; // Salir si no es 1 o 2
                }
            } while (menuEnt == 1 || menuEnt == 2);

            // Preguntar si quiere repetir el programa
            System.out.print("\nPara repetir digite < s >, para salir cualquier tecla: ");
            volver = sc.next().charAt(0);

        } while (volver == 's' || volver == 'S');

        sc.close();
    }
}