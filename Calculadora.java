
package EjerciciosPseint;

import java.util.Scanner;

public class Calculadora {
    
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double num1, num2, resultado;
        int opcion;

        System.out.print("Digite el primer número: ");
        num1 = sc.nextDouble();

        System.out.print("Digite el segundo número: ");
        num2 = sc.nextDouble();

        System.out.println("\nSeleccione la operación:");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");
        System.out.print("Opción: ");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                resultado = num1 + num2;
                System.out.println("\nLa suma es: " + resultado);
                break;
            case 2:
                resultado = num1 - num2;
                System.out.println("\nLa resta es: " + resultado);
                break;
            case 3:
                resultado = num1 * num2;
                System.out.println("\nLa multiplicación es: " + resultado);
                break;
            case 4:
                if (num2 != 0) {
                    resultado = num1 / num2;
                    System.out.println("\nLa división es: " + resultado);
                } else {
                    System.out.println("\nNo es posible dividir entre 0.");
                }
                break;
            default:
                System.out.println("\nOpción inválida.");
        }

        sc.close();
    }
}
