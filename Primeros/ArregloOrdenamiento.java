import java.util.Random;
import java.util.Arrays;

public class ArregloOrdenamiento {
    private int[] datos;

    //Constructor 1: recibe la cantidad de elementos
    public ArregloOrdenamiento(int cantidad) {
        datos = new int[cantidad];
    }

    //Constructor 2: recibe un arreglo ya existente
    public ArregloOrdenamiento(int[] datos) {
        this.datos = datos;
    }

    //Ordenamiento por burbuja
    public void bubbleS(int [] datos) {
        int n = datos.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (datos[j] > datos[j + 1]) {
                    int temp = datos[j]; 
                    datos[j] = datos[j + 1]; 
                    datos[j + 1] = temp; 
                }
            }
        }
    }

    public void selectionS(int [] datos) {
        int n = datos.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (datos[j] < datos[minIndex]) {
                    minIndex = j;
                }
            }
            int temp = datos[minIndex];
            datos[minIndex] = datos[i];
            datos[i] = temp;
        }
    }

    // Método para llenar con números aleatorios
    public void llenarAleatorio(int limite) {
        Random random = new Random();
        for (int i = 0; i < datos.length; i++) {
            datos[i] = random.nextInt(limite);
        }
    }

    public int[] getDatos() {
        return datos;
    }

    public void setDatos(int[] datos) {
        this.datos = datos;
    }

    @Override
    public String toString() {
        return Arrays.toString(datos);
    }
}
