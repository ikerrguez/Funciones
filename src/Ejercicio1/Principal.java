package Ejercicio1;

import java.util.Scanner;

public class Principal {
    static void main(String[] args) {

        double resultado = sumardosNumeros(3.4, 8);
        System.out.println(resultado);

        System.out.println("Dime un número");
        Scanner sc = new Scanner(System.in);
        int numero = sc.nextInt();
        int solucion = 0;
        factorial(numero);
        for (int i = 1; i <= numero; i--) {
            System.out.println(numero * i-1);
            System.out.println();
        }
        System.out.println("el factorial de " + numero+ " es " );

    }

    public static double sumardosNumeros(double x, int y) {
        return x + y;
    }

    private static void factorial(int num) {



        System.out.println();

    }
}