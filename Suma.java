package EjerciciosPseint;

import java.util.Scanner;

public class Suma {

    public static void main(String[] args) {
        // Objetivo del Algoritmo
        System.out.print("Diseñe un algoritmo que solicite dos números y los sume, como resultado ");
        System.out.println("debe mostrar en pantalla (La suma del número A con el número B es: resultado).");
        System.out.println();

        // Declarar variables
        double num1, num2, res;

        // Iniciar variables
        num1 = 0.0;
        num2 = 0.0;
        res = 0.0;

        // Entrada de datos
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite el primer número: ");
        num1 = sc.nextDouble();
        System.out.print("Digite el segundo número: ");
        num2 = sc.nextDouble();

        // Proceso
        res = num1 + num2;

        // Salida de datos
        System.out.println();
        System.out.println("La suma del número " + num1 + " con el número " + num2 + " es: " + res);
        System.out.println();
    }
}


