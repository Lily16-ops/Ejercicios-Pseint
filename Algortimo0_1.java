//Lily Vargas Acero
package EjerciciosPseint;

import java.util.Scanner;
 
public class Algortimo0_1 {

  
    public static void main(String[] args) {
        // 1. Declarar variables, constantes y/o arreglos
        int numero1, numero2, resultado;
        final double CONSTANTE = 3.14;
        int[] arreglo = new int[5];

        // 2. Iniciar variables
        numero1 = 0;
        numero2 = 0;
        resultado = 0;

        // 3. Entrada de datos
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el primer número: ");
        numero1 = sc.nextInt();
        System.out.print("Ingrese el segundo número: ");
        numero2 = sc.nextInt();

        // 4. Proceso
        resultado = numero1 + numero2;

        // Ejemplo de condicional
        if (resultado > 10) {
            System.out.println("El resultado es mayor que 10");
        } else {
            System.out.println("El resultado es menor o igual que 10");
        }

        // Ejemplo de repetición
        System.out.println("Mostrando arreglo:");
        for (int i = 0; i < arreglo.length; i++) {
            arreglo[i] = i + 1;
            System.out.println("arreglo[" + i + "] = " + arreglo[i]);
        }

        // 5. Salida
        System.out.println("La suma es: " + resultado);
    }
}

