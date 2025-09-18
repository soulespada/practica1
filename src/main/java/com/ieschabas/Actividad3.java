package com.ieschabas;
import java.util.Scanner;
public class Actividad3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.println("Introduce tu nombre y tu edad");
        String nombre = scan.nextLine();
        String edad = scan.nextLine();
        System.out.println("Gracias, tu nombre es " +nombre + " y tu edad es de " + edad +" años");

    }


}
