/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Scanner;

public class Par_Impar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char volver;

        do {
            
            System.out.print("\033[H\033[2J");
            System.out.flush();

            
            System.out.println("Diseñe un programa que solicite 2 números por teclado, luego indique si desea la serie");
            System.out.println("par o impar, y muestre la serie desde el menor hasta el mayor.\n");

            int num1, num2, aux;

            
            System.out.print("Digite el primer número: ");
            num1 = sc.nextInt();
            System.out.print("Digite el segundo número: ");
            num2 = sc.nextInt();

            
            while (num1 == num2) {
                System.out.println("El segundo número no puede ser igual al primero.");
                System.out.print("Digite nuevamente el segundo número: ");
                num2 = sc.nextInt();
            }

            
            if (num1 > num2) {
                aux = num2;
                num2 = num1;
                num1 = aux;
            }

            int menuEnt;
            String menu;

            
            do {
                System.out.println("\n Series");
                System.out.println("1. Impar");
                System.out.println("2. Par");
                System.out.print("Digite una opción del menú: ");
                menu = sc.next();

                while (menu.equals("1") || menu.equals("2")) {
                    menuEnt = Integer.parseInt(menu);
                    menu = "";

                    switch (menuEnt) {
                        case 1:
                            System.out.println("\nSerie Impar:");
                            for (int i = num1; i <= num2; i++) {
                                if (i % 2 != 0) {
                                    System.out.print(i + " - ");
                                }
                            }
                            System.out.println();
                            break;
                        case 2:
                            System.out.println("\nSerie Par:");
                            for (int i = num1; i <= num2; i++) {
                                if (i % 2 == 0) {
                                    System.out.print(i + " - ");
                                }
                            }
                            System.out.println();
                            break;
                    }

                    System.out.println("\n----- Series -----");
                    System.out.println("1. Impar");
                    System.out.println("2. Par");
                    System.out.print("Digite una opción del menú: ");
                    menu = sc.next();
                }

            } while (menu.equals("1") || menu.equals("2"));

            
            System.out.print("\nPara repetir digite <s>, para salir cualquier otra tecla: ");
            volver = sc.next().toLowerCase().charAt(0);

        } while (volver == 's');

        sc.close();
    }
}