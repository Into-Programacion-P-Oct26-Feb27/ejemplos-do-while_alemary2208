/*
 Al ejecutar el siguiente código, el usuario puede salir del ciclo cuando
ingrese las siguientes opciones
s
si
yes
y

 */
package ejemplos02;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author reroes
 */
public class Ejemplo02 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        String cadenaFinal = "";
        double nota;
        boolean bandera = true;
        String salida;
        int opcion = 1;
        do {
            System.out.println("Ingrese calificación");
            nota = entrada.nextDouble();
            cadenaFinal = String.format("%s%.2f\n", cadenaFinal, nota);
            entrada.nextLine(); // limpieza de buffer

            System.out.println("Ingrese (s), (y) o (yes) si desea salir del ciclo: ");
            salida = entrada.nextLine();

            switch (salida.toLowerCase()) {
                case "s":
                case "y":
                case "yes":
                    bandera = false; 
                    break;
                default:
                    break;
            }
            
            

        } while (bandera); // (bandera==true)

        System.out.printf("Listado de Notas\n%s\n", cadenaFinal);
    }
}
/*
use switch porque es facil al poner las opciones rapido, ademas  es mas intuitivo,
lo que hice fue crear 3 opciones una con cada posible respuesta que serian "s, y , yes"
y si el usuario llega a digitar una de estas opciones se cierra el cilco, sino si escribe
cualquier otra letra o numero no saldra del ciclo y se puede continuar poniendo las notas
para el listado final
*/
