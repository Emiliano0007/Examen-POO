import java.util.*;

public class Matriz_Ejemplo {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingresa el numero de filas: ");
        int filas = entrada.nextInt();
        System.out.print("Ingresa el numero de columnas: ");
        int columnas = entrada.nextInt();

        MatrizBasica mb = new MatrizBasica();
        int[][] matriz1 = mb.crear(filas, columnas);
        int[][] matriz2 = mb.crear(filas, columnas);
        int[][] matriz3 = mb.crear(filas, columnas);

        mb.imprimir(matriz1, "1");
        mb.imprimir(matriz2, "2");

        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                matriz3[i][j] = matriz1[i][j] + matriz2[i][j];
            }
        }
        mb.imprimir(matriz3, "3 (suma de 1 y 2)");

        mb.porEscalar(matriz1, 2);
        mb.imprimir(matriz1, "1 multiplicada por el escalar 2");

        mb.porEscalar(matriz2, 3);
        mb.imprimir(matriz2, "2 multiplicada por el escalar 3");

        entrada.close();
    }
}

