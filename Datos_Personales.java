package EjerciciosPseint;

public class Datos_Personales {

    public static void main(String[] args) {
        // Objetivo del Algoritmo
        System.out.print("Diseñe un algoritmo que muestre en pantalla su nombre, sexo, edad, ");
        System.out.println("salario (incluyendo centavos) y si tiene o no vehículo de transporte.");
        System.out.println();

        // Declarar 
        final String NOMBRE;
        final char SEXO;
        final int EDAD;
        final double SALARIO;
        final boolean TRANSPORTE;

        // Iniciar 
        NOMBRE = "Lily Victoria Vargas";
        SEXO = 'F';
        EDAD = 20;
        SALARIO = 1356488.35;
        TRANSPORTE = true;

        // Salida 
        System.out.println("    Su nombre es : " + NOMBRE);
        System.out.println("        Usted es : " + SEXO);
        System.out.println("     Usted Tiene : " + EDAD + " años");
        System.out.println("      Usted gana : " + SALARIO + " pesos");
        System.out.println("¿Tiene vehículo? : " + TRANSPORTE);
        System.out.println();
    }
}

