/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Random;
import java.util.Scanner;

public class Guayabita {

    // Método para dibujar el dado según el número
    public static void dado(int num) {
        switch (num) {
            case 1:
                System.out.println("                                     ______");
                System.out.println("                                    |      |");
                System.out.println("                                    |   O  |");
                System.out.println("                                    |______|");
                break;
            case 2:
                System.out.println("                                     ______");
                System.out.println("                                    |O     |");
                System.out.println("                                    |      |");
                System.out.println("                                    |_____O|");
                break;
            case 3:
                System.out.println("                                     ______ ");
                System.out.println("                                    |O     |");
                System.out.println("                                    |   O  |");
                System.out.println("                                    |_____O|");
                break;
            case 4:
                System.out.println("                                     ______ ");
                System.out.println("                                    |O    O|");
                System.out.println("                                    |      |");
                System.out.println("                                    |O____O|");
                break;
            case 5:
                System.out.println("                                     ______ ");
                System.out.println("                                    |O    O|");
                System.out.println("                                    |  O   |");
                System.out.println("                                    |O____O|");
                break;
            case 6:
                System.out.println("                                     ______ ");
                System.out.println("                                    |O    O|");
                System.out.println("                                    |O    O|");
                System.out.println("                                    |O____O|");
                break;
            default:
                System.out.println(":P");
        }
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Random random = new Random();

        String[] jugador;
        int cant, i, pozo, lanzar1, lanzar2, apuesta;

        // Pedir cantidad de jugadores
        do {
            System.out.print("Digite la cantidad de jugadores: ");
            cant = entrada.nextInt();
            if (cant > 6 || cant <= 1) {
                System.out.println("No pueden ser más de 6 jugadores y mínimo 2.");
            }
        } while (cant > 6 || cant <= 1);

        // Leer nombres de jugadores
        jugador = new String[cant];
        entrada.nextLine(); // limpiar buffer
        for (i = 0; i < cant; i++) {
            System.out.print("Nombre del jugador " + (i + 1) + ": ");
            jugador[i] = entrada.nextLine();
        }

        // El pozo empieza con una moneda por jugador
        pozo = cant;

        // Ciclo principal del juego
        while (pozo > 0) {
            for (i = 0; i < cant; i++) {
                System.out.println("____________________________________________________________________________");
                System.out.println("El acumulado del pozo es: " + pozo);

                // Primer lanzamiento
                System.out.println(jugador[i] + ", presiona ENTER para tu primer lanzamiento...");
                entrada.nextLine();
                lanzar1 = random.nextInt(6) + 1;
                dado(lanzar1);

                if (lanzar1 == 1 || lanzar1 == 6) {
                    pozo++;
                    System.out.println("HAS PERDIDO, colocas una moneda en el pozo.");
                } else {
                    // Pedir apuesta
                    do {
                        System.out.print("La apuesta mínima es 1 y la máxima es " + pozo + ": ");
                        apuesta = entrada.nextInt();
                        entrada.nextLine();
                    } while (apuesta <= 0 || apuesta > pozo);

                    // Segundo lanzamiento
                    System.out.println(jugador[i] + ", presiona ENTER para tu segundo lanzamiento...");
                    entrada.nextLine();
                    lanzar2 = random.nextInt(6) + 1;
                    dado(lanzar2);

                    if (lanzar2 > lanzar1) {
                        pozo -= apuesta;
                        System.out.println("HAS GANADO, sacas " + apuesta + " del pozo.");
                    } else {
                        pozo += apuesta;
                        System.out.println("HAS PERDIDO, colocas " + apuesta + " en el pozo.");
                    }
                }

                if (pozo <= 0) break; // Termina si no hay dinero
            }
        }

        System.out.println("____________________________________________________________________________");
        System.out.println("FIN DEL JUEGO, YA NO HAY MÁS DINERO QUE APOSTAR.");
    }
} 