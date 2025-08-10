package EjerciciosPseint;

import java.util.Scanner;

public class Division {

    public static void main(String[] args) {
        
        System.out.print("Diseñe un algoritmo que solicite dos números y los divida, como resultado ");
        System.out.print("debe mostrar en pantalla (La división del número A entre el número B es: ");
        System.out.println("resultado). Si el denominador es cero, deben salir en pantalla: Imposible la división por 0.");
        System.out.println();

        
        double num1, num2, res;

        
        num1 = 0;
        num2 = 0;
        res = 0;

        
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite el primer número: ");
        num1 = sc.nextDouble();
        System.out.print("Digite el segundo número: ");
        num2 = sc.nextDouble();

        
        if (num2 != 0) {
            
            res = num1 / num2;

           
            System.out.println();
            System.out.println("La división de su número " + num1 + " entre su número " + num2 + " es: " + res);
        } else {
            // Salida
            System.out.println();
            System.out.println("Imposible la división por 0");
        }

        System.out.println();
    }
}

