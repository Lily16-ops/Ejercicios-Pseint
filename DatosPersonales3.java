/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Scanner;

public class DatosPersonales3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char volver;

        // Vector de encabezados
        String[] vector = {
            "nombre      |",
            "apellido    |",
            "edad        |",
            "estado      |",
            "telefono    |"
        };

        
        String[][] matriz = new String[5][5];

        do {
            
            for (int l = 0; l < 20; l++) {
                System.out.println();
            }

            
            System.out.println("Llene un vector de dimensión 5 con las palabras nombre, apellido, edad, estado civil y teléfono;");
            System.out.println("y llene una matriz de 4 por 5 con los datos de sus compañeros.");
            System.out.println("Luego de llenar la matriz, la muestre en pantalla de forma organizada.\n");

            
            for (int i = 0; i < 5; i++) {
                System.out.println("Registro " + (i + 1) + ":");
                for (int j = 0; j < 5; j++) {
                    System.out.print("[" + i + "," + j + "] " + vector[j] + ": ");
                    String dato = sc.nextLine();
                    // Rellenar con espacios hasta longitud 12
                    while (dato.length() < 12) {
                        dato += " ";
                    }
                    matriz[i][j] = dato + "|";
                }
                System.out.println();
            }

            
            System.out.println("-----------------------------------------------------------------------------------------|");
            for (int i = 0; i < 5; i++) {
                System.out.print("     " + vector[i]);
            }
            System.out.println();
            System.out.println("-----------------------------------------------------------------------------------------|");

            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    System.out.print("     " + matriz[i][j]);
                }
                System.out.println();
            }

            System.out.println("-----------------------------------------------------------------------------------------|");

            
            System.out.print("\nDigite <s> para repetir o cualquier tecla para salir: ");
            String respuesta = sc.nextLine();
            volver = respuesta.isEmpty() ? 'n' : respuesta.charAt(0);

        } while (volver == 's' || volver == 'S');

        sc.close();
    }
}
