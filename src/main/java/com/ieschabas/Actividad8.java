package com.ieschabas;
/**
 * Clase que calcula el perimetro de un rectangulo
 * @author Adrian Hidalgo
 * @version 1.0
 */
import java.util.Scanner;
public class Actividad8 {
    /**
     * Metodo que dado el input de ancho y largo de un usuario calcula su perimetro
     */
    public static void main(String[] args) {

        //instanciamos el scanner
        Scanner scan = new Scanner(System.in);
        //creamos las variables de ancho y largo que serán introducidas por el usuario
        System.out.println("Introduce el ancho y despues el largo:");
        int a = scan.nextInt();
        int b = scan.nextInt();
        //Hacemos un entero que almacene el calculo del perimetro
        //que es la suma de los lados
        int perimetro = (2*a)+(2*b);
        //con un system.out sacamos el resultado por pantalla
        System.out.println("El perimetro del rectangulo es "+perimetro);
    }
}
