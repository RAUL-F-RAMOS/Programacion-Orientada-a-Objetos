package Ejercicios_For;

import java.util.Scanner;

public class Clase_for {
    public static void main(String[] args) {
        //FizzBuzz el reto es recorre los numeros del 1 al 100
        // reemplasando los multiplos de 3 por Fizz,
        // los multiplos de 5 por Buzz y los multiplos de 3 y 5 por FizzBuzz
        for (int i=1;i<=100;i++ ) {
            if (i%3==0 && i%5==0) {
                System.out.println("FizzBuzz");
            }else if (i%3==0) {
                System.out.println("Fizz");
            }else if (i%5==0) {
                System.out.println("Buzz");
            }else{
                System.out.println(i);
            }
        }

        double notas, prom, suma = 0;
        byte i;

        Scanner entrada = new Scanner(System.in);

        System.out.println("Ingrese sus 5 notas: ");

        for(i = 0; i < 5; i++){

            notas = entrada.nextDouble();

            suma += notas;

        }

        prom = suma / 5;

        System.out.println("El promedio de las 5 notas es = " + prom + " %");

        if (prom >= 70){

            System.out.println("  Aprobado.");

        }
        else{

            System.out.println("  Reprobado.");

        }

        entrada.close();
    }

}

//
//public class ejercicio1 {
//    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//
//        System.out.print("Ingrese un numero");
//        int numero = sc.nextInt();
//
//        System.out.println("\nTabla de multiplicar del" + numero + ":");
//        for (int i=1;i<=10;i++ ) {
//            System.out.println(numero + " * " + i + " = " + (numero*i));
//
//        }
//    }
//
//}