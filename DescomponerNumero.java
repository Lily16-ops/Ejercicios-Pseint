/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Scanner;

public class DescomponerNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char volver;

        do {
            // Limpiar pantalla (simulado)
            System.out.print("\033[H\033[2J");
            System.out.flush();

            // Objetivo del programa
            System.out.println("Diseñe un programa que solicite un número, encuentre cuántos dígitos");
            System.out.println("tiene, lo descomponga y lo muestre en pantalla.\n");

            // Variables
            int num, cant = 0, resid, temp;

            // Entrada
            System.out.print("Escriba un número entero: ");
            num = sc.nextInt();

            // Proceso: contar dígitos
            temp = num;
            while (temp > 0) {
                temp = temp / 10; // parte entera
                cant++;
            }

            // Salida de cantidad de dígitos
            System.out.println("El número tiene " + cant + " dígitos y se descompone así:\n");

            // Proceso de descomposición
            resid = num;
            while (cant > 0) {
                temp = (int) Math.pow(10, cant - 1);
                int parte = num / temp;
                System.out.print(parte + " - ");
                resid = resid % temp;
                num = resid;
                cant--;
            }

            // Preguntar si se repite
            System.out.print("\n\nPara repetir digite <s>, para salir cualquier otra tecla: ");
            volver = sc.next().toLowerCase().charAt(0);

        } while (volver == 's');

        sc.close();
    }
}
