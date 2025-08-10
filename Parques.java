/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Random;
import java.util.Scanner;

public class Parques {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        
        String volver;
        
        do {
            
            System.out.println("Diseñe un algoritmo que muestre dos números aleatorios del 1 al 6 (como los dados),");
            System.out.println("si saca dos números iguales (1,1 o 2,2 ... 6,6) saldrá un mensaje 'Lanzar de nuevo'.");
            System.out.println("Si se logran 3 pares seguidos, se mostrará '¡Saca una ficha!'.");
            System.out.println("Si no saca par, se mostrará 'Lanza de nuevo!'.");
            
            int cont = 0;
            int dado1, dado2;
            
            do {
                System.out.println();
                System.out.println("Lanzamiento " + (cont + 1) + ". Presione ENTER para lanzar...");
                sc.nextLine();
                
                dado1 = random.nextInt(6) + 1;
                dado2 = random.nextInt(6) + 1;
                
                if (dado1 == dado2) {
                    cont++;
                    System.out.println("Ha sacado par de " + dado1);
                    
                    if (cont == 3) {
                        System.out.println();
                        System.out.println("¡Saca una ficha!");
                        cont = 3;
                    }
                } else {
                    System.out.println("Ha sacado " + dado1 + " y " + dado2 + ". ¡Lanza de nuevo!");
                    cont = 3;
                }
                
            } while (cont != 3);
            
            System.out.println();
            System.out.print("Para repetir digite <s>, para salir cualquier otra tecla: ");
            volver = sc.nextLine();
            
        } while (volver.equalsIgnoreCase("s"));
        
        sc.close();
    }
}