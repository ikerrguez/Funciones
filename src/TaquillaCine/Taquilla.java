package TaquillaCine;

import java.util.Scanner;

public class Taquilla {
    static void main(){

        System.out.println("El precio base de la pelicula es de " + GestorEntrada.PRECIO);

        Scanner sc = new Scanner(System.in);
        System.out.println("Pelicula");
        String pelicula = sc.nextLine();
        System.out.println("Edad");
        int edad = sc.nextInt();
        System.out.println("Espectador?");
        boolean espectador = sc.nextBoolean();
        System.out.println("El precio sería " + GestorEntrada.calcularPrecioFinal(edad,espectador));

        System.out.println("Introduzca su butaca");
        int butaca = sc.nextInt();
        System.out.println("Vas a ver la peli "+pelicula +" , tienes " +edad+" años " + espectador+ " en la butaca número "+butaca);
    }
}


