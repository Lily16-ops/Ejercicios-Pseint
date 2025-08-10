
package EjerciciosPseint;
import java.util.Scanner;

/**
 *
 * @author Lily Victoria
 */
public class AlgoritmoCentinela {

    public static void main(String[] args) { 
        System.out.println("Bienvenido");
        char volver;
        Scanner scanner = new Scanner (System.in);
        do {
        
        System.out.println("Digite una tecla:");
        String entrada = scanner.nextLine();
        volver = entrada.charAt(0);
        System.out.println("Esto es lo que ingresaste:" + volver);
        limpiarPantalla ();
        }
         
        while (volver != 'S' && volver != 's');
       
        
    }
    
    
     
     
    public static void limpiarPantalla (){
    for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
    
}