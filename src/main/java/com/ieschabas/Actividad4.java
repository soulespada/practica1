package com.ieschabas;
import java.util.Scanner;
public class Actividad4 {
    public static void main(String[] args) {

        //Instanciamos el scanner para introducir input
        Scanner scan = new Scanner(System.in);

        //declaramos el double por que PI es decimal
        double Pi = 3.14;
        System.out.println("Introduce el radio que desees con decimal: ");

        //creamos la variable que guarde el input y pedimos el input
        double radio = scan.nextDouble();

        //creamos una variable que almacene el resultado
        double calculadora = Pi * (radio *radio);

        System.out.println("El area del circulo con radio: " + radio + " es de: "+calculadora);


    }
}
