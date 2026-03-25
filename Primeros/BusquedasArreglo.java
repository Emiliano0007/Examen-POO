/*import java.util.Random;

import java.util.*;



public class BusquedasArreglo
{

 public static void main(String args[])

 {

   Scanner entrada = new Scanner(System.in);

   System.out.print ("Cuántos elementos: ");

   int n = entrada.nextInt();

   int a[]=new int[n];

   Arreglo arreglo1 = new Arreglo();

   arreglo1.llenarAleatorio(a);

   arreglo1.imprimir(a);


   entrada.close();

 }

}



 class Arreglo {



  // Método para llenar con números aleatorios

  public void llenarAleatorio(int datos[]) {

    Random random = new Random();

    for (int i = 0; i < datos.length; i++) {

      datos[i] = random.nextInt(20);

    }

  }





  public void imprimir(int datos[]) {

    for (int i = 0; i < datos.length; i++) {

      System.out.println(datos[i]+" ");

    }

  }

}*/

//Codigo corregido

import java.util.*;
 class Arreglo2 {

  public int busquedalineal1 (int valor, int datos[]) {

    int posicion = (-1);
    for (int i = 0; i < datos.length; i++) {

      if (valor == datos[i]) {

        posicion = i + 1;
        return posicion;
      } 
    }
    return posicion;
  }

  public void busquedalineal2 (int valor, int datos[]) {

    for (int i = 0; i < datos.length; i++) {

      if (valor == datos[i]) {

        System.out.println("El valor se encuentra en la posición: " + (i + 1));
        return;
      } 
    }
    System.out.println("El valor no se encuentra en el arreglo.");
  }

  // Método para llenar con números aleatorios

  public void llenarAleatorio(int datos[]) {

    Random random = new Random();

    for (int i = 0; i < datos.length; i++) {

      datos[i] = random.nextInt(20);

    }

  }

  public void imprimir(int datos[]) {

    for (int i = 0; i < datos.length; i++) {

      System.out.println(datos[i]+" ");

    }

  }

}
