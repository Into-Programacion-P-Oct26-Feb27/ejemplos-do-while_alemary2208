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
            informe = String.format ("%s\n", informe);
            suma = suma + contador;
            
            contador = contador + 1;
        } while (contador <= 10);
        System.out.printf("%d\n", suma);
        informe = String.format("%sLa suma es: %d\n", informe, suma);
        System.out.printf("%s\n", informe);
    }

}
/*
1) Informe: 

2)
*/