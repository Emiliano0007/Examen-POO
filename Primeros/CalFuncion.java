/*import java.util.*;
public class Prueba {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Float cateto1, cateto2, hipotenusa;
        System.out.print("Ingrese el valor del primer cateto: ");
        cateto1 = scanner.nextFloat();
        System.out.print("Ingrese el valor del segundo cateto: ");
        cateto2 = scanner.nextFloat();
        hipotenusa = (float) Math.sqrt(Math.pow(cateto1, 2) + Math.pow(cateto2, 2));
        System.out.print("El valor de la hipotenusa es: " + hipotenusa);

        scanner.close();
    }

} */

/*import java.util.*;
public class Prueba {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int n;
        double fact;

        System.out.print("Ingrese un número n: ");
        n = scanner.nextInt();
        double e_aprox = 0;
        int cont = 0;

        while (cont <= n) {
            e_aprox += 1 / calcularFactorial(cont);
            cont++;
        }

        fact = calcularFactorial(n);
        System.out.print("El factorial de " + n + " es: " + fact);
        System.out.println();
        System.out.print("La aproximación de e es: " + e_aprox);
        scanner.close();
    }

    public static double calcularFactorial(int n) {
        if (n == 0) {
            return 1;
        } else {
            return n * calcularFactorial(n - 1);
        }
    }

}*/

//Si el metodo esta dentro del mismo archivo de la funcion main, debe de tener static:
//Si el metodo esta en otra clase, no es necesario poner static.

/* public class Prueba {
    public static void main(String[] args) {
        Rectangulo rect1 = new Rectangulo();
        System.out.println(rect1); 

        Rectangulo rect2 = new Rectangulo(3.4, 9.8);
        System.out.println(rect2);

        System.out.println("El área del rectángulo 2 es: " + rect2.getArea());
        rect2.setAlto(4.5);
        System.out.println(rect2.toString());
    }
}
    */

//como llamamos a getArea deL RECTANGULO 2?
        // System.out.println("El área del rectángulo 2 es: " + rect2.getArea());

//Establece 4.5 como alto del rectangulo 2 y ejecutar toString
        //rect2.setAlto(4.5);
        //System.out.println(rect2.toString());

/*import java.util.*;
public class Prueba {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double sal, ayuda = 0;
        int numh;

        System.out.print("Ingrese el salario: ");
        sal = scanner.nextDouble();
        System.out.print("¿Cuantos hijos tiene? ");
        numh = scanner.nextInt();

        if (numh == 0) {
            ayuda = 0;
        } else if (numh == 1 || numh == 2) {
            ayuda = sal * 0.30;
        } else if ( numh >= 3) {
            ayuda = sal * 0.45;
        } 

        System.out.print("La ayuda que recibirá es: " + ayuda);
        scanner.close();
    }
}*/

// suma = suma + num; es lo mismo que suma += num;

/*import java.util.*;

public class Prueba {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int mes, n;
        double capital, interes;
        System.out.print("Ingrese el capital: ");
        capital = scanner.nextDouble();
        System.out.print("Ingrese el número de meses: ");
        n = scanner.nextInt();
        double tasa = 0.075;
        mes = 1;
        
        while (mes <= n) {
            interes = capital * (tasa/12);
            System.out.println("Periodo " + mes + ": " + capital);
            capital += interes;
            mes++; 
        }
        
        System.out.println("------------------------------------------------------------");
        System.out.println("El capital final después de " + n + " meses es: " + capital);
        System.out.println("Gracias por su preferencia.");
        scanner.close();

    
    }

} */

/* 
public class Prueba {
    public static void main(String[] args) {
        int i, k;

        for (i = 1; i <= 10; i++) {
            System.out.println("-------------");
            System.out.println("Tabla del " + i);
            System.out.println("-------------");
            for (k = 1; k <= 10; k++) {
                System.out.println(i + " x " + k + " = " + (i * k));
            }
            System.out.println("-------------");
            System.out.println();
        }
    
    }

}*/

/*
import java.util.*;
public class Primos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n, i, cont;
        System.out.print("Ingrese un número: ");
        n = scanner.nextInt();
        System.out.println("Los números primos menores o iguales a " + n + " son:");
        
        for (i = 2; i <= n; i++) {
            cont = 0;
            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    cont++;
                }
            }
            if (cont == 2) {
                System.out.print(i + " ");
            }
        }
        scanner.close();
    }
}
    */

public class CalFuncion {
    public static void main (String[] args) {
        int x, y;
        double f;

        for (x = 2; x <= 8; x += 2) {
            for (y = 6; y <= 21; y += 3) {
                f = (Math.pow(x, 2) - Math.pow(y, 2)) / (Math.pow(x, 2) + Math.pow(y, 2));
                System.out.printf("f(%d;%d) = %.4f\n", x, y, f);
            }
            System.out.println();
        }
    }
}





//DecimalFormat salida = new DecimalFormat("#.####");
//DecimalFormat salida = new DecimalFormat("0.0000");

//La diferencia entre ambos es que el primero no muestra los ceros a la derecha, mientras que el segundo sí los muestra.
/*Ejemplo 
double numero = 3.5;
DecimalFormat salida1 = new DecimalFormat("#.####");
DecimalFormat salida2 = new DecimalFormat("0.0000");
System.out.println(salida1.format(numero)); // Salida: 3.5
System.out.println(salida2.format(numero)); // Salida: 3.5000
 */


