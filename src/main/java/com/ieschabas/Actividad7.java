package com.ieschabas;
/**
 * Clase que convierte un decimal a entero mediante casting
 * @author Adrian Hidalgo
 * @version 1.0
 */
public class Actividad7 {
    /**
     * Metodo que convierte un double determinado a int mediante el casting (int)
     */
    public static void main(String[] args) {
        double decimal = 25.5;
        //para convertirlo a entero hay que hacer un cast poniendo (int) detras de la variable
        int enteroConvertido= (int) decimal;
        //imprimimos por pantalla la conversion y nos damos cuenta de que al convertir se pierde el decimal
        System.out.println("El numero decimal: "+decimal + " al ser convertido a entero pierde los decimales: " + enteroConvertido);

    }

}
