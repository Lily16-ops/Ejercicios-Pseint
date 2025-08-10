package EjerciciosPseint;

import java.util.Scanner;

public class Multiplicacion {

    public static void main(String[] args) {
     
        System.out.print("Diseñe un algoritmo que solicite dos números y los multiplique, como resultado ");
        System.out.println("debe mostrar en pantalla (El producto del número A con el número B es: resultado).");
        System.out.println();

       
        double num1, num2, res;
        char volver;

         
        num1 = 0;
        num2 = 0;
        res = 0;
        volver = 'N'; // valor inicial de ejemplo

       
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite el primer número: ");
        num1 = sc.nextDouble();
        System.out.print("Digite el segundo número: ");
        num2 = sc.nextDouble();

        
        res = num1 * num2;

        // Salida de Datos
        System.out.println();
        System.out.println("El producto del número " + num1 + " con el número " + num2 + " es: " + res);
        System.out.println();
    }
}
