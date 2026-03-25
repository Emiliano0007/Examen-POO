/* 
import java.util.*;

public class PracticaI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Double r, theta, x, y;

        System.out.print("Ingrese la distancia del punto desde el origen (r): ");
        r = scanner.nextDouble(); 
        System.out.print("Ingrese el angulo formado por la línea y el eje x (theta): ");
        theta = scanner.nextDouble(); 

        x = r * Math.cos(Math.toRadians(theta));
        y = r * Math.sin(Math.toRadians(theta)); 

        System.out.print("Las coordenadas cartesianas del punto son : (" + x + ", " + y + ")");

        scanner.close();
    }

}

*/
/*
import java.util.*;
public class PracticaI {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double angulo;
        int grados, minutos, segundos;

        System.out.print("Ingrese un ángulo en formato decimal: ");
        angulo = scanner.nextDouble(); 

        grados = (int) angulo;
        minutos = (int)((angulo - grados) * 60);
        segundos = (int)(((angulo - grados) * 60 - minutos) * 60);
        System.out.print("El ángulo en grados, minutos y segundos es: " + grados + "° " + minutos + "' " + segundos + "\"");

        scanner.close();
    }

}
*/


//Cadenas


/*public class PracticaI {
    public static void main(String[] args) {
        int n;
        String frase;
        frase = new String("Yo solo se que nada se nada");
        System.out.println("La frase es: ");
        System.out.println(frase);
        n = frase.length();
        System.out.println("El numero de letras es: " + n); 
        System.out.println(frase.toUpperCase());
        String subString = frase.substring(4, 11);
        System.out.println("La subcadena es: " + subString);
        System.out.println(frase.contains("no"));
        int compara = frase.compareTo("YO solo se que nada se nada");
        System.out.println(compara);
        System.out.println(frase.endsWith("Ver"));
        System.out.println(frase.charAt(n-1));

    }
}*/

/*public class Producto {
    private String nombre;
    private int stock;
    private double precio;
    
    public String getNombre () {
        return nombre;
    }
    
    public void setNombre (String newNombre) {
        this.nombre = newNombre;
    }
    
    public int getStock (){
        return stock;
    }
    
    public void setStock (int newStock) {
        if (newStock >= 0) {
            this.stock = newStock;
        } else if (newStock < 0) {
            System.out.println("Error: El stock no puede ser negativo");
        }
    }
    
    public double getPrecio () {
        return precio;
    }
    
    public void setPrecio (double newPrecio){
        if (newPrecio < 0.10){
            this.precio = 0.10;
        } else {
            this.precio = newPrecio;
        }
    }
    
}*/

public class Socio {
    private String nombre;
    private int edad;
    private double cuotaMensual1;
    private boolean estaPagado;
    
    public Socio (String nombre, int edad, double cuotaMensual1) {
        
        this.nombre = nombre;
        setEdad(edad);
        setCuotaMensual1(cuotaMensual1);
    }
    
    public int getEdad (){
        return edad;
    }
    
    public void setEdad (int newEdad) {
        if (newEdad > 14) {
            this.edad = newEdad;
        } else {
            this.edad = 0;
            System.out.println("Edad no permitida");
        }
    }
    
    public double getCuotaMensual1 () {
        return cuotaMensual1;
    }
    
    public void setCuotaMensual1 (double newCuotaMensual1){
        if (newCuotaMensual1 >= 25){
            this.cuotaMensual1 = newCuotaMensual1;
        } else {
            this.cuotaMensual1 = 25;
        }
    }
    
    public boolean isEstaPagado () {
        return estaPagado;
    }
    
    public void setEstaPagado (boolean newEstaPagado) {
        this.estaPagado = newEstaPagado;
    }

    public String getNombre() {
    return nombre;
}
    
    public void intentarEntrar () {
        if (this.edad > 14 && this.estaPagado){
            System.out.println("¡Bienvenido!");
        } else {
            System.out.println("Acceso Denegado");
        }
    }
   
}