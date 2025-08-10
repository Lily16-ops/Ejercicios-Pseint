package EjerciciosPseint;

import java.util.Scanner;

public class Colores {

    public static void main(String[] args) {
        // Objetivo del Algoritmo
        System.out.print("Diseñe un algoritmo que muestre un menú: Amarillo = 1, azul = 2, rojo = 3. ");
        System.out.print("Luego solicite al usuario digitar dos de estos números para descifrar la combinación. Ejemplo: 1 y 3, ");
        System.out.print("el resultado mostrado en pantalla (su combinación es naranja). ");
        System.out.println("Recuerde que el usuario puede colocar el mismo número dos veces y números fuera del rango.");

        // Declarar variables
        int color1, color2;
        String resultado;

        // Iniciar variables
        color1 = 0;
        color2 = 0;
        resultado = "";

        // Entrada de datos
        Scanner sc = new Scanner(System.in);
        System.out.println();
        System.out.println("MENU");
        System.out.println("1. Amarillo");
        System.out.println("2. Azul");
        System.out.println("3. Rojo");
        System.out.println();
        System.out.print("Seleccione el primer número de color: ");
        color1 = sc.nextInt();
        System.out.print("Seleccione el segundo número de color: ");
        color2 = sc.nextInt();

        // Proceso 1: Validar que los colores estén en el menú
        if ((color1 <= 3 && color1 > 0) && (color2 <= 3 && color2 > 0)) {
            // Proceso 2: Validar que no sean el mismo color
            if (color1 != color2) {
                // Proceso 3: Verde
                if ((color1 == 1 && color2 == 2) || (color2 == 1 && color1 == 2)) {
                    resultado = "Verde";
                }
                // Proceso 4: Naranja
                if ((color1 == 1 && color2 == 3) || (color2 == 1 && color1 == 3)) {
                    resultado = "Naranja";
                }
                // Proceso 5: Violeta
                if ((color1 == 2 && color2 == 3) || (color2 == 2 && color1 == 3)) {
                    resultado = "Violeta";
                }
            } else {
                // Proceso 6: Solo Amarillo
                if (color1 == 1) {
                    resultado = "Amarillo";
                }
                // Proceso 7: Solo Azul
                if (color1 == 2) {
                    resultado = "Azul";
                }
                // Proceso 8: Solo Rojo
                if (color1 == 3) {
                    resultado = "Rojo";
                }
                // Proceso 9: Concatenar resultado
                resultado = resultado + ". Seleccionó el mismo color.";
            }

            // Salida de datos
            System.out.println();
            System.out.println("El color es: " + resultado);

        } else {
            // Salida de datos en caso de error
            System.out.println();
            System.out.println("En el menú no existe el color.");
        }

        System.out.println();
    }
}
