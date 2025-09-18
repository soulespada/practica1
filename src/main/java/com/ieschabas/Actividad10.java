package com.ieschabas;
/**
 * Clase que suma,resta,divide o multiplica dos numeros introducidos por el usuario
 * @author Adrian Hidalgo
 * @version 1.0
 */
import java.util.Scanner;
public class Actividad10 {
    /**
     * Metodo que escanea dos numeros introducidos por el usuario y mediante un switch case se realiza una operacion(suma,resta,multiplicacion,division) a peticion del usuario
     */
    public static void main(String[] args) {
        //Actividad 10: Programa una mini-calculadora que permita al usuario elegir entre sumar,
        //restar, multiplicar o dividir dos números.
        Scanner scan = new Scanner(System.in);
        System.out.println("Introduce el primer numero:");
        //escaneamos el primer numero
        float a = scan.nextFloat();
        System.out.println("Introduce el segundo numero");
        //escaneamos el segundo numero
        float b = scan.nextFloat();
        System.out.println("Introduce un numero del 1 al 4 para elegir la operacion:");
        System.out.println("Introduce 1 para SUMAR");
        System.out.println("Introduce 2 para RESTAR");
        System.out.println("Introduce 3 para MULTIPLICAR");
        System.out.println("Introduce 4 para DIVIDIR");
        int elegir = scan.nextInt();
        //hacemos un switch con cada operacion segun elija el usuario y almacenamos la respuesta en la variable resultado
        //usamos float para permitir los decimales
        switch(elegir){
            case 1://sumar
                float resultadoSuma = a+b;
                System.out.println("El resultado de la suma es: " + resultadoSuma);
                break;
            case 2://restar
                float resultadoResta = a-b;
                System.out.println("El resultado de la resta es: " + resultadoResta);
                break;
            case 3://multiplicar
                float resultadoMultiplicacion = a*b;
                System.out.println("El resultado de la multiplicacion es: " + resultadoMultiplicacion);
                break;
            case 4://dividir
                float resultadoDivision = a/b;
                System.out.println("El resultado de la division es: " + resultadoDivision);
                break;
        }


    }
}
