/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Scanner;

public class AreaPerimetro {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int menu;
        double ladoA = 0, ladoB = 0, ladoC = 0, radio = 0, area = 0, perimetro = 0;

        // Menú principal
        System.out.println("MENU");
        System.out.println("1. Triángulo");
        System.out.println("2. Rectángulo");
        System.out.println("3. Círculo");
        System.out.print("Seleccione una opción del menú: ");
        menu = sc.nextInt();

        switch (menu) {
            case 1:
                System.out.println("\nTriángulo");

                System.out.print("Digite la base: ");
                ladoA = sc.nextDouble();
                while (ladoA <= 0) {
                    System.out.println("\nRecuerde que la base de un triángulo no puede ser menor o igual a 0");
                    System.out.print("Digite nuevamente la base: ");
                    ladoA = sc.nextDouble();
                }

                System.out.print("Digite la altura: ");
                ladoB = sc.nextDouble();
                while (ladoB <= 0) {
                    System.out.println("\nRecuerde que la altura de un triángulo no puede ser menor o igual a 0");
                    System.out.print("Digite nuevamente la altura: ");
                    ladoB = sc.nextDouble();
                }

                area = (ladoA * ladoB) / 2;
                ladoC = Math.sqrt(Math.pow(ladoA, 2) + Math.pow(ladoB, 2));
                perimetro = ladoA + ladoB + ladoC;

                System.out.println("\nLa Figura es un:   Triángulo");
                System.out.println("Su área es:        " + area + " metros cuadrados");
                System.out.println("Su perímetro es:   " + perimetro + " metros");
                break;

            case 2:
                System.out.println("\nRectángulo");

                System.out.print("Digite el lado A: ");
                ladoA = sc.nextDouble();
                System.out.print("Digite el lado B: ");
                ladoB = sc.nextDouble();

                while (ladoA <= 0 || ladoB <= 0) {
                    System.out.println("\nRecuerde que los lados de un rectángulo no pueden ser menores o iguales a 0");
                    System.out.print("Digite nuevamente el lado A: ");
                    ladoA = sc.nextDouble();
                    System.out.print("Digite nuevamente el lado B: ");
                    ladoB = sc.nextDouble();
                }

                area = ladoA * ladoB;
                perimetro = (2 * ladoA) + (2 * ladoB);

                System.out.println("\nLa Figura es un:   Rectángulo");
                System.out.println("Su área es:        " + area + " metros cuadrados");
                System.out.println("Su perímetro es:   " + perimetro + " metros");
                break;

            case 3:
                System.out.println("\n-------------- Círculo ------------------");

                System.out.print("Digite el radio: ");
                radio = sc.nextDouble();

                while (radio <= 0) {
                    System.out.println("\nRecuerde que el radio no puede ser menor o igual a 0");
                    System.out.print("Digite nuevamente el radio: ");
                    radio = sc.nextDouble();
                }

                area = Math.PI * Math.pow(radio, 2);
                perimetro = 2 * Math.PI * radio;

                System.out.println("\nLa Figura es un:        Círculo");
                System.out.println("Su área es:             " + area + " metros cuadrados");
                System.out.println("Su circunferencia es:   " + perimetro + " metros");
                break;

            default:
                System.out.println("La opción del menú no existe");
        }

        sc.close();
    }
}
