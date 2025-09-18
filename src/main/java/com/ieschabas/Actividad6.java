package com.ieschabas;
import java.util.Scanner;
public class Actividad6 {
    public static void main(String[] args) {
        //programa que determine si un numero ingresado es par o impar
        //instanciamos el scanner
        Scanner scan = new Scanner(System.in);
        System.out.println("Ingresa un numero y te dire si es par o impar: ");
        int numero = scan.nextInt();
        numero = numero%2;
        if(numero==1){
            System.out.println("El numero que has introducido es impar");
        }else{
            System.out.println("El numero que has introducido es par");
        }
    }
}
