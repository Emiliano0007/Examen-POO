import java.util.*;


public class ArregloEstadisticas {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el tamaño del arreglo: ");
        int tamano = scanner.nextInt();
        // Constructor 1
        Arreglo arreglo1 = new Arreglo(tamano);
        arreglo1.llenarTeclado();

        System.out.println("Arreglo 1: " + arreglo1);
        System.out.println("Promedio: " + arreglo1.promedio());
        System.out.println("El elemento mas grande es: " + arreglo1.maximo());

        // Constructor 2
        int[] numeros = {5, 8, 2, 9, 1};
        Arreglo arreglo2 = new Arreglo(numeros);

        System.out.println("Arreglo 2: " + arreglo2);
        System.out.println("Promedio: " + arreglo2.promedio());

        scanner.close();
       
    }

}


class Arreglo {

    private int[] values;


    public Arreglo(int cantidad) {
        values = new int[cantidad];
    }

    public Arreglo(int[] values) { 
        this.values = values; 
    }

    // Método para llenar con números aleatorios
    public void llenarAleatorio(int limite) {
        Random random = new Random();
        for (int i = 0; i < values.length; i++) {
            values[i] = random.nextInt(limite);
        }
    }

    //Metodo para llenar desde el teclado
    public void llenarTeclado() {
        Scanner scanner = new Scanner(System.in);
        for (int i = 0; i < values.length; i++) {
            System.out.print("Ingrese el valor para la posición " + i + ": ");
            values[i] = scanner.nextInt();
        }
        scanner.close();
    }

    // Método para calcular el promedio
    public double promedio() {
        int suma = 0;
        for (int i = 0; i < values.length; i++) {
            suma += values[i];
        }
        return (double) suma / values.length;
    }

    public int maximo() {
        int max = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] > max) {
                max = values[i];
            }
        }
        return max;   
    }

    // Método para obtener el valor mínimo
    public int minimo() {
        int min = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] < min) {
                min = values[i];
            }
        }
        return min;
    }

    public String toString() {
        return Arrays.toString(values);
    }
    
}
