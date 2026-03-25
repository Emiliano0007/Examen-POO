//Matrices en Java

/*
Las matrices son estructuras de datos que permiten almacenar y organizar datos en forma de filas y columnas. 
En Java, las matrices se pueden declarar y utilizar de varias maneras. A continuación, se muestra un ejemplo básico de cómo declarar, inicializar y acceder a una matriz en Java:

public class Matrices {
    public static void main(String[] args) {
        // Declaración e inicialización de una matriz de enteros
        int[][] matriz = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Acceso a los elementos de la matriz
        System.out.println("Elemento en la posición (0,0): " + matriz[0][0]); // Imprime 1
        System.out.println("Elemento en la posición (1,2): " + matriz[1][2]); // Imprime 6
        System.out.println("Elemento en la posición (2,1): " + matriz[2][1]); // Imprime 8

        // Recorrer la matriz utilizando bucles anidados
        System.out.println("Elementos de la matriz:");
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(); // Salto de línea después de cada fila
        }
    }
}

En este ejemplo, se declara una matriz de enteros de 3x3 y se inicializa con valores del 1 al 9. 
Luego, se accede a algunos elementos específicos de la matriz y se recorre toda la matriz utilizando bucles anidados para imprimir todos sus elementos.

NOTA: 
Num. columnas:
- matriz[0].length
Num. filas:
- matriz.length

COMO FUNCIONA EL FOR ANIDADO:
El primer bucle (for externo) itera a través de las filas de la matriz, utilizando la variable 'i' para acceder a cada fila.
El segundo bucle (for interno) itera a través de las columnas de la fila actual, utilizando la variable 'j' para acceder a cada elemento dentro de esa fila.

CREACION CON VARIABLES ALEATORIAS:
import java.util.*;
public class Matrices {
    public static void main(String[] args) {
        int filas = 3;
        int columnas = 3;
        int[][] matriz = new int[filas][columnas];
        Random rand = new Random();

        // Llenar la matriz con números aleatorios entre 0 y 9
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = rand.nextInt(10); // Genera un número aleatorio entre 0 y 9
            }
        }

        // Imprimir la matriz
        System.out.println("Matriz generada:");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(); // Salto de línea después de cada fila
        }
    }
}

IMPRIMIR MATRIZ CON FUNCION:
import java.util.*;
public class Matrices {
    public static void main(String[] args) {
        int filas = 3;
        int columnas = 3;
        int[][] matriz = new int[filas][columnas];
        Random rand = new Random();

        // Llenar la matriz con números aleatorios entre 0 y 9
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz[i][j] = rand.nextInt(10); // Genera un número aleatorio entre 0 y 9
            }
        }

        // Imprimir la matriz utilizando una función
        System.out.println("Matriz generada:");
        imprimirMatriz(matriz);
    }

    public static void imprimirMatriz(int[][] matriz) {
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println(); // Salto de línea después de cada fila
        }
    }
}
*/