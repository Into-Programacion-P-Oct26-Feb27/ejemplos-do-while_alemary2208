/*
Que se genere una solución que permita presenta lo siguiente, con una sola cadena
acumuladora

1
2
3
4
5
6
7
8
9
10

Y presente la suma
 */
package ejemplos02;

/**
 *
 * @author reroes
 */
public class Ejemplo01 {

    public static void main(String[] args) {
        int contador = 1;
        int suma = 0;
        String informe = "";
        do {
            //informe = String.format("%s%d\n", informe, contador);
            informe = String.format("%s\n", informe);
            suma = suma + contador;

            contador = contador + 1;
        } while (contador <= 10);
        System.out.printf("%d\n", suma);
        informe = String.format("%sLa suma es: %d\n", informe, suma);
        System.out.printf("%s\n", informe);
    }

}
/*
1) Informe: Toma lo que ya estaba guardado en informe informe contendrá la lista completa de todos los números del 1 al 10, uno debajo del otro.


2)Toma lo que ya estaba guardado en informe sin incluir el número contador.Empieza vacío (""), en cada vuelta del 
ciclo solo va acumulando líneas en blanco y no guarda los números del 1 al 10.

*/
