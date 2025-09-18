package com.ieschabas;
/**
 * Clase que comprueba si un numero esta entre 1 y 100
 * @author Adrian Hidalgo
 * @version 1.0
 */
import java.util.Scanner;
public class Actividad9 {
    /**
     * Metodo que mediante un if comprueba si un numero introducido por usuario está entre 1 y 100 o no
     */
    public static void main(String[] args) {
        //Actividad 9: Desarrolla un programa que utilice operadores lógicos para comprobar si un
        //número está entre 1 y 100.
        //abrimos scaner
        Scanner scan = new Scanner(System.in);
        System.out.println("Introduce un numero:");
        //creamos la variable int de input
        int numero = scan.nextInt();
        //creamos una condicion que compruebe si el numero es igual o mayor que 1 Y menor o igual que 100
        if(numero >= 1 && numero<=100){
            //si se cumple, imprimimos por pantalla que si que entra
            System.out.println("Tu numero " +numero + " está entre 1 y 100" );
            // si no se cumple imprimimos que no esta dentro del rango
        }else {
            System.out.println("Tu numero "+numero+" no está entre el rango de 1 y 100");
        }

    }
}
