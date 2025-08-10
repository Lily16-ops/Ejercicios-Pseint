/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package EjerciciosPseint;

import java.util.Scanner;

public class DatosPersonales2 {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        
        String nombre;
        char sexo;
        int edad;
        double salario;
        boolean transporte;

        
        System.out.print("Digite su nombre: ");
        nombre = sc.nextLine();

        System.out.print("Digite su sexo (H,M): ");
        sexo = sc.next().charAt(0);

        System.out.print("Digite su edad: ");
        edad = sc.nextInt();

        System.out.print("Digite su salario (con centavos): ");
        salario = sc.nextDouble();

        System.out.print("¿Tiene vehículo? (true = Si, false = No): ");
        transporte = sc.nextBoolean();

        
        System.out.println();
        System.out.println("    Su nombre es : " + nombre);
        System.out.println("        Usted es : " + sexo);
        System.out.println("     Usted Tiene : " + edad + " años");
        System.out.println("      Usted gana : " + salario + " pesos");
        System.out.println("¿Tiene vehículo? : " + transporte);

        sc.close();
    }
}
