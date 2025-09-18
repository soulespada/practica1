package com.ieschabas;
import java.util.Scanner;
public class Actividad5 {
    public static void main(String[] args) {
        //instanciamos el scanner
        Scanner scan = new Scanner(System.in);
        System.out.println("Introduce dos numeros");

        //creamos la variable que almacene los numeros
        int a = scan.nextInt();
        int b = scan.nextInt();
        //hacemos los system out con el calculo respectivo dentro
        System.out.println("La suma de "+a+" y de "+ b +" da: "+(a+b));
        System.out.println("La resta de "+a+" y de "+ b +" da: "+(a-b));
        System.out.println("La multiplicacion de "+a+" y de "+ b +" da: "+(a*b));
        System.out.println("La divison de "+a+" y de "+ b +" da: "+(a/b));

    }
}
