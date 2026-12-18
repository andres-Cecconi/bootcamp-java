// Documentacion oficial en https://dev.java
package variables;

/*
Esto es un ejemplo
de comentario
en varias lineas
* */

/**
 * clase publica principal Main - este es el programa y esto es un ejemplo de Javadoc
 */
public class Main {
    public static void main(String[] args) {

        //variable
        String ejemploVariableString = "Este es un ejemplo de variable";

        //constante
        final String EJEMPLO_CONSTANTE_STRING = "Este es un ejemplo de constante";

        //datos primitivos
        byte numeroDe8Bits = 127;
        short numeroDe16Bits = 32767;
        int numeroDe32Bits = 2147483647;
        long numeroDe64Bits = 922337203700000000L;
        float numeroDecimal32Bits = 3.14F; //la F al final es para decirle a java que es estrictamente un float de 32bit, sino por defecto java toma cualquier decimal como double
        double numeroDecimal64Bits = 3.14;
        char caracter = 'A'; //comilla simple, comilla doble es String
        boolean bool = true;
        String texto = "Ejemplo de cadena de texto"; //String no es primitivo, es una clase ya que posee metodos

        System.out.println("Hola, Java");
    }
}
