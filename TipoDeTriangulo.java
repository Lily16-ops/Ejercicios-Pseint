/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Scanner;

public class TipoDeTriangulo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String volver;
        int menu;
        double angA, angB, angC, ladoA, ladoB, ladoC;

        do {
            
            System.out.println("El tipo de triángulo que se tiene,");
            System.out.println("Muestre un menu que pida si se ingresarán ángulos o lados.");
            System.out.println("No existen lados ni ángulos menores o iguales a cero.\n");

            
            angA = angB = angC = 0;
            ladoA = ladoB = ladoC = 0;
            menu = 0;

            
            System.out.println("MENU");
            System.out.println("1. Ángulos");
            System.out.println("2. Lados");
            System.out.print("Seleccione una opción del menú: ");
            menu = sc.nextInt();

            switch (menu) {
                case 1:
                    System.out.println("\nTriángulo por Ángulos");

                    
                    do {
                        System.out.println("\nRecuerde que los ángulos deben ser mayores a 0");
                        System.out.print("Digite el ángulo A: ");
                        angA = sc.nextDouble();
                        System.out.print("Digite el ángulo B: ");
                        angB = sc.nextDouble();
                    } while (angA <= 0 || angB <= 0);

                    
                    angC = 180 - (angA + angB);

                    if (angC > 0) {
                        
                        if (angA == 90 || angB == 90 || angC == 90) {
                            System.out.println("Es un triángulo: RECTÁNGULO");
                        }
                        if (angA > 90 || angB > 90 || angC > 90) {
                            System.out.println("Es un triángulo: OBTUSÁNGULO");
                        }
                        if (angA < 90 && angB < 90 && angC < 90) {
                            System.out.println("Es un triángulo: ACUTÁNGULO");
                        }
                    } else {
                        System.out.println("Ángulos Incorrectos");
                    }
                    break;

                case 2:
                    System.out.println("\nTriángulo por Lados");

                    
                    do {
                        System.out.println("\nRecuerde que los lados deben ser mayores a 0");
                        System.out.print("Digite el lado A: ");
                        ladoA = sc.nextDouble();
                        System.out.print("Digite el lado B: ");
                        ladoB = sc.nextDouble();
                        System.out.print("Digite el lado C: ");
                        ladoC = sc.nextDouble();
                    } while (ladoA <= 0 || ladoB <= 0 || ladoC <= 0);

                    // Validar que se pueda formar un triángulo
                    if (ladoA < ladoB + ladoC && ladoB < ladoA + ladoC && ladoC < ladoA + ladoB) {
                        // Clasificación por lados
                        if (ladoA == ladoB || ladoB == ladoC || ladoC == ladoA) {
                            if (ladoA == ladoB && ladoB == ladoC) {
                                System.out.println("Es un triángulo: EQUILÁTERO");
                            } else {
                                System.out.println("Es un triángulo: ISÓSCELES");
                            }
                        } else {
                            System.out.println("Es un triángulo: ESCALENO");
                        }
                    } else {
                        System.out.println("Lados Incorrectos");
                    }
                    break;

                default:
                    System.out.println("La opción del menú no existe");
            }

            // Preguntar si quiere repetir
            System.out.print("\nPara repetir digite <s>, para salir cualquier tecla: ");
            volver = sc.next();
        } while (volver.equalsIgnoreCase("s"));

        sc.close();
    }
}
