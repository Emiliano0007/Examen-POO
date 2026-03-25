/*
import java.util.*; 
   public class PruebaMetodos {
       public static void main(String[] args) {

              Scanner scanner = new Scanner(System.in);
              Float peso, altura, imc;
              String nombre;
              System.out.print("Ingrese el nombre del paciente: ");
              nombre = scanner.nextLine();
              System.out.print("Ingrese su peso en kilogramos: ");
              peso = scanner.nextFloat();
              System.out.print("Ingrese su altura en metros (Ej: 1.75): ");
              altura = scanner.nextFloat();
              imc = getIMC(peso, altura);
              System.out.print("El IMC de " + nombre + " es: " + imc);
              evaluarIMC(nombre, imc);
    
              scanner.close();
         }

         public static Float getIMC(Float peso, Float altura) {
              return peso / (altura * altura);

            }

            public static void evaluarIMC(String nombre, Float imc) {
                if (imc < 18.5) {
                    System.out.println("\n" + nombre + " está bajo de peso.");
                } else if (imc >= 18.5 && imc < 24.9) {
                    System.out.println("\n" + nombre + " tiene un peso normal.");
                } else if (imc >= 25 && imc < 29.9) {
                    System.out.println("\n" + nombre + " tiene sobrepeso.");
                } else {
                    System.out.println("\n" + nombre + " tiene obesidad.");
                }
    }

} 
*/

/*import java.util.*;
public class Rectangulo {
    private Double base;
    private Double altura;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double base, altura;

        System.out.print("Ingrese la base del rectángulo: ");
        base = scanner.nextDouble();
        System.out.print("Ingrese la altura del rectángulo: ");
        altura = scanner.nextDouble();

        Rectangulo rectangulo = new Rectangulo(base, altura);
        System.out.println("El área del rectángulo es: " + rectangulo.calcularArea());

        scanner.close();
    }

    public Rectangulo(Double base, Double altura) {
        this.base = base;
        this.altura = altura;
    }

    public Double calcularArea() {
        return this.base * this.altura;
    }
}
*/

/*public class Rectangulo {
    double ancho, alto;

    public Rectangulo(double a, double b) {
        ancho = a;
        alto = b;
    }

    public Rectangulo() {
        ancho = 2;
        alto = 1;
    }

    public double getArea() {
        return ancho * alto;
    }

    public double getAncho() {
        return ancho;
    }

    public void setAlto (double magnitud) {
        alto = magnitud;
    }

    public String toString() {
        String cadena ="Rectangulo de " + ancho + " por " + alto +  " u lineales.";
        return cadena;
    }

}
*/

/*1) Realiza el cálculo de pi con las serie de Leibnitz

2 Y el número e con la serie: */

// e = 1 + 1/1! + 1/2! + 1/3! + ... + 1/n! 
/* 
import java.util.*;
public class Leibnitz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        double pi_aprox = 0;

        System.out.print("Ingrese el número de términos para aproximar pi: ");
        n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            pi_aprox += Math.pow(-1, i) / (2 * i + 1);
        }
        pi_aprox *= 4; // Multiplicamos por 4 para obtener pi

        System.out.println("La aproximación de pi es: " + pi_aprox);
        scanner.close();
    }
}
    */


// 2) numero e con la serie: e = 1 + 1/1! + 1/2! + 1/3! + ... + 1/n!
/*
import java.util.*;
public class Leibnitz {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;
        double e_aprox = 0;

        System.out.print("Ingrese el número de términos para aproximar e: ");
        n = scanner.nextInt();

        for (int i = 0; i <= n; i++) {
            e_aprox += 1 / calcularFactorial(i);
        }

        System.out.println("La aproximación de e es: " + e_aprox);
        scanner.close();
    }

    public static double calcularFactorial(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * calcularFactorial(n - 1);
        }
    }
}
*/
/*Factorial con for:

public static double calcularFactorial(int n) {
    double factorial = 1;
    for (int i = 1; i <= n; i++) {
        factorial *= i;
    }
    return factorial;
}
*/

import java.util.*;
public class SerieE 
{    public static double miFactorial(int valor) 
    {
        double f = 1;
        for (int i = 1; i <= valor; i++) 
        {
            f = f * i;
        }
        return f;
    }

    public static double calcularE(int n) 
    {
        double s = 0;
        for (int i = 0; i <= n; i++) 
        {
            s = s + (1 / miFactorial(i));
        }
        return s;
    }

    public static void main(String args[]) {
    Scanner entrada = new Scanner(System.in);
    int n;
    System.out.print("Ingresa el valor de n : ");
    n = entrada.nextInt();
    // System.out.println("Factorial "+miFactorial(n));
    double r = calcularE(n);   //llamado al método calcularPi
    System.out.println("Valor aprox. de E = "+r);
    entrada.close();
    }

}