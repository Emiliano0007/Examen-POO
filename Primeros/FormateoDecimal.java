/* 
import java.util.*;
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

} 
    */

/* 
import java.util.*;
public class Prueba {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        double a,b,c, x; 

        System.out.println("Ingrese el valor de a: ");
        a = scanner. nextDouble();
        System.out.println("Ingrese el valor de b: ");
        b = scanner. nextDouble();
        System.out.println("Ingrese el valor de c: "); 
        c = scanner. nextDouble();
        x = (-b + Math.sqrt(Math.pow(b,2) - 4*a*c)) / (2*a); 
        System.out.println("El valor de x1 es: " + x); 
        x = (-b - Math. sqrt(Math. pow(b,2) - 4*a*c)) / (2*a);
        System.out.println("El valor de x2 es: " + x);
        scanner.close();
}
}
*/

/*import java.util.*;
public class Prueba {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double value = 6.789;
        int num = 7;
        float r1, r2, r3;
        boolean positivo = true;

        r1 = (float) (num * value); 
        r2 = (float) Math.floor (value);
        r3 = (float) Math.ceil(value);

        System.out.println("El valor de r1 es: " + r1);
        System.out.println("El valor de r2 es: " + r2);
        System.out.println("El valor de r3 es: " + r3);
        System.out.println ("El Logaritno matutal de " + num + " es: " + Math.log(num));  
        System.out.println ("Ingrese el valor de value: ");
        value = scanner.nextDouble(); 
        
        if (value < 0) {
            positivo = false;
            System.out.println("El valor es negativo");
        } else {
            System.out.println("El valor es positivo");
        }
 
        scanner.close();
    }

}
    */
   


import java.text.DecimalFormat;

   public class FormateoDecimal {
       public static void main(String[] args) {
           double numero = 1234567.89123;

           // Crear un objeto DecimalFormat con un patrón específico
           DecimalFormat df = new DecimalFormat("#,###.00");

           // Formatear el número
           String numeroFormateado = df.format(numero);

           // Mostrar el número formateado
           System.out.println("Número formateado: " + numeroFormateado);
       }
   }

   