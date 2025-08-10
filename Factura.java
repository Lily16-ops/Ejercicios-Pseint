/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Scanner;

public class Factura {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double IVA = 0.19;
        String volver;

        do {
            // Información inicial
            System.out.println("Diseñe un algoritmo que solicite el nombre de un artículo, su valor unitario, cantidad a llevar,");
            System.out.println("y si es o no de la canasta familiar. Si no es de la canasta familiar se suma el IVA del 19%.");

            String canasta, articulo, mas;
            int cantidad;
            double precio, ivaPrd, ivaAcm, subtotal, totalParcial, total;

            ivaAcm = 0.0;
            total = 0.0;

            // Repetir para cada producto
            do {
                ivaPrd = 0.0;
                totalParcial = 0.0;
                subtotal = 0.0;

                System.out.print("\nNombre del Artículo: ");
                articulo = sc.nextLine();

                System.out.print("             Precio: ");
                precio = Double.parseDouble(sc.nextLine());

                System.out.print("           Cantidad: ");
                cantidad = Integer.parseInt(sc.nextLine());

                System.out.print("      Canasta (s/n): ");
                canasta = sc.nextLine();

                // Calcular total parcial
                totalParcial = precio * cantidad;

                // Calcular IVA si no es de canasta
                if (!canasta.equalsIgnoreCase("s")) {
                    ivaPrd = totalParcial * IVA;
                }

                // Calcular subtotal por producto
                totalParcial = totalParcial - ivaPrd;
                subtotal = totalParcial + ivaPrd;

                // Acumular totales
                total += totalParcial;
                ivaAcm += ivaPrd;

                // Mostrar resultados por producto
                System.out.println("      Total Parcial:   " + totalParcial);
                System.out.println("                IVA:   " + ivaPrd);
                System.out.println("  Subtotal Producto:   " + subtotal);

                System.out.println();
                System.out.println("    Subtotal Compra:   " + total);
                System.out.println("      IVA Acumulado:   " + ivaAcm);

                // Otro artículo
                System.out.print("\nDigite <s> para ingresar otro artículo, de lo contrario cualquier tecla: ");
                mas = sc.nextLine();

            } while (mas.equalsIgnoreCase("s"));

            // Mostrar totales finales
            System.out.println("\n----------- GRACIAS POR SU COMPRA -----------------");
            System.out.println("\n    Subtotal Compra:   " + total);
            System.out.println("      IVA Acumulado:   " + ivaAcm);

            total = total + ivaAcm;
            System.out.println("      Total a Pagar:   " + total);

            // Volver al menú
            System.out.print("\nPara repetir digite <s>, para salir cualquier tecla: ");
            volver = sc.nextLine();

        } while (volver.equalsIgnoreCase("s"));

        sc.close();
    }
}

