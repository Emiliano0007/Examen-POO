/*public class MyClass {
    public static void main(String[] args) {
        Punto miPunto1 = new Punto();
        System.out.println(miPunto1);
        Punto miPunto2 = new Punto(5, 23);
        System.out.println(miPunto2); 
        double[] coords = miPunto2.convertirACoordenadasRectangulares(); 
        System.out.println("Coordenadas rectangulares: x = " + coords[0] + ", y = " + coords[1]);
    }
} */

/*public class MyClass {
    public static void main(String[] args) {
        System.out.println();
        Album album1 = new Album("Thriller", "Pop", 13, "Michael Jackson", "1982");
        System.out.println(album1);
        System.out.println();
        Album album2 = new Album("The Dark Side of the Moon", "Progressive Rock", 10, "Pink Floyd", "1973");
        System.out.println(album2);
        System.out.println();
        Album album3 = new Album("Back in Black", "Hard Rock", 10, "AC/DC", "1980");
        System.out.println(album3);
    }
}
    */

/*public class MyClass {
    public static void main(String[] args){
        Producto p1 = new Producto();
        p1.setNombre("Laptop");
        p1.setStock(10);
        p1.setPrecio(999.99);
        
        System.out.println("\nProducto: " + p1.getNombre()); //Para que "Producto" se imprima con un salto de linea y ajustado a la izquierda, se puede usar \n al inicio de la cadena y \t para agregar una tabulación antes del nombre del producto.
        System.out.println("Stock: " + p1.getStock());
        System.out.println("Precio: $" + p1.getPrecio());

        Producto p2 = new Producto();
        p2.setNombre("Celular");
        p2.setStock(-5); 
        p2.setPrecio(0.05);
        System.out.println("Producto: " + p2.getNombre());
        System.out.println("Stock: " + p2.getStock());
        System.out.println("Precio: $" + p2.getPrecio());
    }
}
    */

//

/*public class MyClass{
    public static void main(String[] args) {
        Socio socio1 = new Socio("Juan", 25, 27.80); 
        System.out.println("Socio: " + socio1.getNombre());
        System.out.println("Edad registrada: " + socio1.getEdad());
        System.out.println("Cuota asignada: $" + socio1.getCuotaMensual1());
        socio1.intentarEntrar();
        System.out.println();
        System.out.println("---------------------------------------------------");
        Socio socio2 = new Socio("Lucia", 25, 30.00);
        socio2.setEstaPagado(true);
        System.out.println("Socio " + socio2.getNombre());
        socio2.intentarEntrar();
        System.out.println();
        socio2.setEdad(5);
        socio2.intentarEntrar();
        
    }
}*/
/*import java.util.Scanner;
public class MyClass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        System.out.print("Numero de elementos: ");
        n = scanner.nextInt();
        System.out.print("Numero de elementos: ");
        Arreglo arreglo1 = new Arreglo(n);
        System.out.println("Arreglo 1: " + arreglo1);
        arreglo1.llenarAleatorio(10);
        System.out.println("Arreglo 1: " + arreglo1);
        Arreglo arreglo2 = new Arreglo(n);
        arreglo2.llenarAleatorio(10);
        System.out.println("Arreglo 2: " + arreglo2);
        System.out.println("Producto punto: " + ppunto(arreglo1.getValues(), arreglo2.getValues()));
        int c[] = new int[n];
        Arreglo arreglo3 = new Arreglo(c);
        sumaVectores(arreglo1.getValues(), arreglo2.getValues(), arreglo3.getValues());
        System.out.println("Suma de vectores: " + arreglo3);
        scanner.close();
    }
    public static void sumaVectores(int[] x, int[] y, int[] c) {
        for (int i = 0; i < x.length; i++) {
            c[i] = x[i] + y[i];
        }
    }
    public static int ppunto(int[] x, int[] y){
        int suma = 0;
        for (int i = 0; i < x.length; i++) {
            suma += x[i] * y[i];
        }
        return suma;
    }
}*/


/*import java.util.*;

public class MyClass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero de elementos: ");
        int n = scanner.nextInt();
        Arreglo arreglo1 = new Arreglo(n);
        System.out.println("Arreglo 1: " + arreglo1);
        arreglo1.llenarTeclado();
        System.out.println("Arreglo 1: " + arreglo1);
        System.out.println("¿Está ordenado? " + verificarOrden(arreglo1.getValues()));

        scanner.close();
    }

    public static boolean verificarOrden(int x[]) {
        for (int i = 0; i < x.length - 1; i++) {
            if (x[i] > x[i + 1]) {
                return false;
            }
        }
        return true;
    }
}*/

import java.util.*;

/*public class MyClass {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Numero de elementos: ");
        int n = scanner.nextInt();
        ArregloOrdenamiento arreglo = new ArregloOrdenamiento(n);
        arreglo.llenarAleatorio(100);
        System.out.println("Arreglo: " + arreglo);
        arreglo.bubbleS(arreglo.getDatos());
        System.out.println("Arreglo ordenado: " + arreglo);
        scanner.close();
    }
}
*/

public class MyClass
{

 public static void main(String args[])

 {

   Scanner entrada = new Scanner(System.in);

   System.out.print ("Cuántos elementos: ");

   int n = entrada.nextInt();

   int a[]=new int[n];

   Arreglo2 arreglo1 = new Arreglo2();

   arreglo1.llenarAleatorio(a);

   arreglo1.imprimir(a); 

   System.out.print ("\n Que dato buscas? ");
   //int valor = entrada.nextInt();
   
   //Para usar busquedalineal2:


   /*int pos = arreglo1.busquedalineal1(valor, a);

   if (pos != -1) {
       System.out.println("El dato " + valor + " se encuentra en la posición " + pos);
   } else {
       System.out.println("El dato " + valor + " no se encuentra en el arreglo");
   }*/

    entrada.close();

  }

}
