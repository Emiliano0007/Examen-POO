public class Main {
    public static void main(String[] args) {
        int a = 5;
        int b = 10;
        int c = a^2;
        System.out.println("Hello, World! This is a sample Java program.");
        System.out.println("The value of a is: " + a);
        System.out.println("The value of b is: " + b);
        System.out.println ("The sum of a and b is: " + (a + b));
        System.out.println("The value of c (a squared) is: " + c);
        Helper.displayMessage();

    }
}

class Helper {
    public static void displayMessage() {
        System.out.println("This is a helper class method.");
    }
}

// El error está en que no se puede tener dos clases públicas en un mismo archivo Java.
// Para corregirlo, se debe mover la clase Helper a un archivo separado llamado Helper.java
// o cambiar la visibilidad de la clase Helper a package-private (eliminando la palabra 'public').
// En este caso, hemos optado por cambiar la visibilidad de la clase Helper a package-private.
// Además, se corrigió un error tipográfico en el mensaje de salida.

// Nota: Asegúrate de que el archivo se llame Main.java para que coincida con la clase pública Main.

// Aprendiendo java, esto es lo que se debe debe de saber 
/* 1.- Sintaxis básica: 
   - Declaración de variables
   - Tipos de datos
   - Estructuras de control (if, for, while)
   - Métodos y funciones
    - Clases y objetos
*/

/* 2.- Estructuras de control: 
   - Condicionales (if, else if, else, switch)
   - Bucles (for, while, do-while)
   - Manejo de excepciones (try, catch, finally)
*/

/* 3.- Programación orientada a objetos (POO):
   - Clases y objetos
   - Herencia
   - Polimorfismo
   - Encapsulamiento
   - Abstracción
*/

// Explicación de los conceptos básicos de Java:

// Java es un lenguaje de programación orientado a objetos que se utiliza para desarrollar aplicaciones de todo tipo, desde aplicaciones móviles hasta aplicaciones empresariales.
// La sintaxis de Java es similar a la de otros lenguajes de programación como C++ y C#, lo que facilita el aprendizaje para aquellos que ya están familiarizados con estos lenguajes.
// En Java, todo el código debe estar contenido dentro de una clase. La clase principal debe tener un método main, que es el punto de entrada de la aplicación.
// Las variables en Java deben ser declaradas con un tipo de dato específico, como int, double, String, etc.
// Las estructuras de control permiten controlar el flujo de ejecución del programa mediante condicionales y bucles.
// La programación orientada a objetos es un paradigma de programación que utiliza "objetos" para representar datos y métodos. Java es un lenguaje completamente orientado a objetos, lo que significa que todo en Java es un objeto, excepto los tipos de datos primitivos.
// La herencia permite crear nuevas clases basadas en clases existentes, lo que facilita la reutilización del código.
// El polimorfismo permite que una misma operación se comporte de diferentes maneras según el contexto.
// El encapsulamiento es el principio de ocultar los detalles internos de una clase y exponer solo lo necesario a través de métodos públicos.

/* Para declarar una variable en Java, se debe especificar el tipo de dato seguido del nombre de la variable. Por ejemplo:
int numero = 10;
String mensaje = "Hola, Mundo!";
*/

/* Para estructuras de control, un ejemplo de un bucle for sería:
for (int i = 0; i < 10; i++) {
    System.out.println("Iteración: " + i);
}
*/

/* Un ejemplo de una clase en Java sería:
class Persona {
    String nombre;
    int edad;

    // Constructor
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Método
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre + ", Edad: " + edad);
    }
}
*/

// Datos primitivos en Java: Los tipos de datos primitivos en Java son los tipos de datos más básicos y se utilizan para almacenar valores simples. Aquí están los principales tipos de datos primitivos en Java:
/* Tipos de datos primitivos en Java:
   - byte: para enteros muy pequeños (8 bits).
   - short: para enteros pequeños (16 bits).
   - int: para enteros (32 bits).
   - long: para enteros grandes (64 bits).
   - float: para números de punto flotante de precisión simple (32 bits).
   - double: para números de punto flotante de precisión doble (64 bits).
   - boolean: para valores verdaderos o falsos.
   - char: para representar un solo carácter.
*/

//Variables no numericas en Java:
/* Java también soporta varios tipos de datos no numéricos, como:
   - String: para representar cadenas de texto.
   - char: para representar un solo carácter.
   - boolean: para representar valores verdaderos o falsos.
   
   Ejemplos:
   String saludo = "Hola";
   char letra = 'A';
   boolean esVerdadero = true;
*/ 

//Variables numéricas en Java:
/* Java soporta varios tipos de datos numéricos, como:
   - int: para enteros (números sin decimales).
   - double: para números de punto flotante (números con decimales).
   - float: para números de punto flotante de precisión simple.
   - long: para enteros grandes.
   -short: para enteros pequeños.
   -byte: para enteros muy pequeños.
   -unsigned types (a partir de Java 8 con Byte, Short, Integer y Long wrappers). 
   
   Ejemplos:
   int numeroEntero = 100;
   double numeroDecimal = 99.99;
   float numeroFlotante = 10.5f;
   byte numeroByte = 25;
   long numeroGrande = 100000L;
*/

//Tipos de cambio en Java:
/* En Java, los tipos de datos pueden ser convertidos de un tipo a otro mediante casting. Hay dos tipos de casting:
   - Casting implícito: cuando se convierte un tipo de dato más pequeño a uno más grande automáticamente.
   - Casting explícito: cuando se convierte un tipo de dato más grande a uno más pequeño manualmente.

   Ejemplos:
   // Casting implícito
   int numeroEntero = 100;
   double numeroDecimal = numeroEntero; // Se convierte automáticamente a double

   // Casting explícito
   double numeroDecimal2 = 99.99;
   int numeroEntero2 = (int) numeroDecimal2; // Se convierte manualmente a int
*/

// Clases y objetos en Java:
/* En Java, una clase es una plantilla para crear objetos. Un objeto es una instancia de una clase.
   Ejemplo de una clase y creación de un objeto:
   
   class Coche {
       String marca;
       String modelo;

       // Constructor: En esta parte se inicializan los atributos de la clase
       public Coche(String marca, String modelo) {
           this.marca = marca;
           this.modelo = modelo;
       }

       // Método: Muestra la información del coche
       public void mostrarInfo() {
           System.out.println("Marca: " + marca + ", Modelo: " + modelo);
       }
   }

   // Creación de un objeto: En esta parte se crea una instancia de la clase Coche
   Coche miCoche = new Coche("Toyota", "Corolla");
   miCoche.mostrarInfo();
*/

// Operadores en Java:
/* Los operadores en Java se utilizan para realizar operaciones aritméticas, lógicas y de comparación. Algunos ejemplos incluyen:
   - Aritméticos: +, -, *, /, % (% es el operador módulo. Devuelve el resto de una división) 
   - Comparación: ==, !=, >, <, >=, <=
   - Lógicos: &&, ||, !
   - Asignación: =, +=, -=, *=, /= (+= es una forma abreviada de escribir una operación de suma y asignación. Por ejemplo, x += 5 es equivalente a x = x + 5)
   - Incremento/Decremento: ++, -- (++ incrementa el valor de una variable en 1, mientras que -- lo decrementa en 1)
   - Bitwise: &, |, ^, ~, <<, >>, >>> (operaciones a nivel de bits) (<< es el operador de desplazamiento a la izquierda, >> es el operador de desplazamiento a la derecha con signo, y >>> es el operador de desplazamiento a la derecha sin signo)
        Ejemplo de Bitwise: 
    int x = 5;      // En binario: 0101
    int y = 3;      // En binario: 0011
    int z = x & y;  
    // z será 1 (en binario: 0001) porque solo el último bit es 1 en ambos números

    // Ejemplo de Operador Ternario:
    int a = 10;
    int b = 20;
    int max = (a > b) ? a : b; // max será 20 (: significa " de lo contrario " y ? significa " si " ) 
    System.out.println("El valor máximo es: " + max);
    // El operador ternario es una forma abreviada de escribir una declaración if-else.



*/

// Comstantes en Java:
/* En Java, una constante es un valor que no puede cambiar durante la ejecución del programa. Se declara utilizando la palabra clave 'final'.
   Ejemplo:
   final double PI = 3.14159;
   final int MAX_USUARIOS = 100;
*/

// Input y Output en Java:
/* En Java, se pueden utilizar las clases Scanner y System.out para manejar la entrada y salida de datos.
   Ejemplo de entrada (input) utilizando Scanner:
   
   import java.util.Scanner;

   Scanner scanner = new Scanner(System.in);
   System.out.print("Ingrese su nombre: ");
   String nombre = scanner.nextLine();
   System.out.println("Hola, " + nombre + "!");

   Ejemplo de salida (output) utilizando System.out:
   
   System.out.println("Este es un mensaje de salida.");
   System.out.print("Este es otro mensaje sin salto de línea.");
*/

//Class DECIMAL FORMAT, dentro de java.lang y java.text
/* La clase DecimalFormat en Java se utiliza para formatear números decimales de acuerdo con un patrón específico. Permite controlar la apariencia de los números, como el número de decimales, el uso de comas como separadores de miles, y otros aspectos del formato numérico.

   Ejemplo de uso de DecimalFormat:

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

   En este ejemplo, el patrón "#,###.00" indica que se deben usar comas como separadores de miles y que se deben mostrar dos decimales. El resultado sería "1,234,567.89".
*/ 

//Clase
/* Una clase en Java es una plantilla o modelo que define un conjunto de atributos y métodos que comparten los objetos de ese tipo. 
Se utiliza para crear objetos específicos.*/

//Constructores
/* Un constructor en Java es un bloque de código especial que se utiliza para inicializar objetos. Se llama automáticamente cuando se crea un objeto de una clase. */

//Métodos
/* Un método en Java es un bloque de código que realiza una tarea específica. Se define dentro de una clase y puede ser llamado para ejecutar esa tarea. */

//Ejemplo de clase, constructor y método en Java:

/* class Persona {
    String nombre;
    int edad;

    // Constructor
    public Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Método
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre + ", Edad: " + edad);
    }
}

*/ 

//toString()
/* El método toString() en Java es un método predefinido en la clase Object que se utiliza para obtener una representación en forma de cadena de un objeto.
    Ejemplo de uso de toString():
    
    class Persona {
         String nombre;
         int edad;
    
         public Persona(String nombre, int edad) {
              this.nombre = nombre; //this.nombre se refiere al atributo de la clase, mientras que nombre se refiere al parámetro del constructor
              this.edad = edad;
         }
    
         @Override
         public String toString() {
              return "Persona[nombre=" + nombre + ", edad=" + edad + "]";
         }
    }
    
    public class Main {
         public static void main(String[] args) {
              Persona persona = new Persona("Juan", 30);
              System.out.println(persona.toString());
         }
    }
    
    En este ejemplo, el método toString() se ha sobrescrito para proporcionar una representación personalizada del objeto Persona. Cuando se llama a persona.toString(), devuelve una cadena que describe el objeto.
    */

    //Constructor defaiult
/* Un constructor por defecto en Java es un constructor que no tiene parámetros y se proporciona automáticamente si no se define ningún constructor en la clase. 
    Ejemplo de constructor por defecto:
    
    class Persona {
         String nombre;
         int edad;
    
         // Constructor por defecto
         public Persona() {
              this.nombre = "Desconocido";
              this.edad = 0;
         }
    }
    
    En este ejemplo, si se crea un objeto de la clase Persona sin proporcionar argumentos, se utilizará el constructor por defecto para inicializar los atributos nombre y edad con valores predeterminados.
    */ 


    //Clase String
/* La clase String en Java es una clase predefinida que se utiliza para representar cadenas de texto. Es inmutable, lo que significa que una vez creada, su valor no puede cambiar.

Concatenación de Strings: 
La concatenación de Strings en Java se puede realizar utilizando el operador + o el método concat().
Ejemplo de concatenación de Strings:
String saludo = "Hola";
String nombre = "Mundo";
String mensaje = saludo + ", " + nombre + "!"; // Usando el operador +
String mensaje2 = saludo.concat(", ").concat(nombre).concat("!"); // Usando el método concat()
System.out.println(mensaje2); // Imprime: Hola, Mundo!

Métodos comunes de la clase String:
- length(): Devuelve la longitud de la cadena.
- equals(): Compara dos cadenas para verificar si son iguales.
- compareTo(): Compara dos cadenas lexicográficamente.
- charAt(): Devuelve el carácter en una posición específica.
- indexOf(): Devuelve la posición de la primera aparición de un carácter o una subcadena.
- substring(): Devuelve una parte de la cadena.
- toUpperCase(): Convierte la cadena a mayúsculas.
- toLowerCase(): Convierte la cadena a minúsculas.
- trim(): Elimina los espacios en blanco al inicio y al final de la cadena.

Ejemplo de uso de algunos métodos de la clase String:
String texto = "  Hola, Mundo!  ";
System.out.println("Longitud: " + texto.length()); // Imprime la longitud de la cadena
System.out.println("Texto sin espacios: '" + texto.trim() + "'"); // Imprime el texto sin espacios al inicio y al final
System.out.println("Texto en mayúsculas: " + texto.toUpperCase()); // Imprime el texto en mayúsculas
System.out.println("Texto en minúsculas: " + texto.toLowerCase()); // Imprime el texto en minúsculas
System.out.println("Índice de 'Mundo': " + texto.indexOf("Mundo")); // Imprime el índice de la subcadena "Mundo"
System.out.println("Carácter en la posición 7: " + texto.charAt(7)); // Imprime el carácter en la posición 7
String subcadena = texto.substring(2, 7); // Obtiene la subcadena desde el índice 2 hasta el índice 6
System.out.println("Subcadena: " + subcadena); // Imprime la subcadena obtenida



*/

//Arreglos en Java
/* Un arreglo en Java es una estructura de datos que almacena una colección de elementos del mismo tipo. Los arreglos tienen un tamaño fijo y se accede a sus elementos mediante índices.

Ejemplo de declaración e inicialización de un arreglo:
int[] numeros = new int[5]; // Declaración de un arreglo de enteros con tamaño 5
numeros[0] = 10; // Asignación de valores a los elementos del arreglo
numeros[1] = 20;
numeros[2] = 30;
numeros[3] = 40;
numeros[4] = 50;

También se puede declarar e inicializar un arreglo en una sola línea:
int[] numeros = {10, 20, 30, 40, 50}; // Declaración e inicialización de un arreglo de enteros

Acceso a elementos de un arreglo:
int primerNumero = numeros[0]; // Acceso al primer elemento del arreglo
int segundoNumero = numeros[1]; // Acceso al segundo elemento del arreglo
System.out.println("Primer número: " + primerNumero); // Imprime: Primer número: 10
System.out.println("Segundo número: " + segundoNumero); // Imprime: Segundo número: 20

Recorrido de un arreglo utilizando un bucle for:
for (int i = 0; i < numeros.length; i++) {
    System.out.println("Número en la posición " + i + ": " + numeros[i]);
}
    En este ejemplo, se recorre el arreglo numeros utilizando un bucle for y se imprime cada elemento junto con su posición en el arreglo. La propiedad length se utiliza para obtener el tamaño del arreglo y evitar errores de índice fuera de rango.

    

    */


//Metodos getters y setters en Java
/* Los métodos getters y setters en Java son métodos utilizados para acceder y modificar los atributos de una clase de manera controlada. 
   - Un getter es un método que devuelve el valor de un atributo.
   - Un setter es un método que establece el valor de un atributo.

    Ejemplo de una clase con métodos getters y setters:
    class Persona {
        private String nombre;
        private int edad;

        // Getter para el atributo nombre
        public String getNombre() {
            return nombre;
        }

        // Setter para el atributo nombre
        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        // Getter para el atributo edad
        public int getEdad() {
            return edad;
        }

        // Setter para el atributo edad
        public void setEdad(int edad) {
            this.edad = edad;
        }
    }

    En este ejemplo, la clase Persona tiene dos atributos privados: nombre y edad. Los métodos getNombre() y getEdad() son getters que devuelven los valores de estos atributos, 
    mientras que los métodos setNombre() y setEdad() son setters que permiten modificar los valores de los atributos de manera controlada. Esto es parte del principio de 
    encapsulamiento en la programación orientada a objetos, que busca proteger los datos y controlar el acceso a ellos a través de métodos públicos.

    */
   
    // if (flag) { "if flag es lo mismo que if (flag == true) "
    //     System.out.println("El valor es positivo.");} 

    //for(;;) { "Un bucle for sin condiciones es un bucle infinito. Se ejecutará indefinidamente hasta que se interrumpa manualmente o se utilice una declaración de ruptura (break) dentro del bucle para salir de él." }

    // ArayList en Java
/* ArrayList es una clase en Java que forma parte del paquete java.util y se utiliza para almacenar una colección de elementos de manera dinámica. 
A diferencia de los arreglos tradicionales, los ArrayList pueden crecer o reducir su tamaño automáticamente según sea necesario.

Ejemplo de uso de ArrayList:
import java.util.ArrayList;
public class EjemploArrayList {
    public static void main(String[] args) {
        // Crear un ArrayList de String
        ArrayList<String> nombres = new ArrayList<>();

        // Agregar elementos al ArrayList
        nombres.add("Juan");
        nombres.add("María");
        nombres.add("Pedro");

        // Acceder a elementos del ArrayList
        System.out.println("Primer nombre: " + nombres.get(0)); // Imprime: Primer nombre: Juan

        // Modificar un elemento del ArrayList
        nombres.set(1, "Ana"); // Cambia "María" por "Ana"

        // Eliminar un elemento del ArrayList
        nombres.remove(2); // Elimina "Pedro"

        // Recorrer el ArrayList utilizando un bucle for-each
        for (String nombre : nombres) {
            System.out.println(nombre);
        }
    }
}

En este ejemplo, se crea un ArrayList de String llamado nombres. Se agregan tres nombres al ArrayList utilizando el método add(). 
Luego, se accede al primer elemento utilizando el método get(), se modifica el segundo elemento con el método set(), y se elimina el tercer elemento con el método remove(). 
Finalmente, se recorre el ArrayList utilizando un bucle for-each para imprimir los nombres restantes.
*/