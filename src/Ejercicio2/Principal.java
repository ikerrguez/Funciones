package Ejercicio2;

import java.util.Scanner;

public class Principal {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la palabra");
        String palabraTeclado = sc.nextLine();
        System.out.println("Introduce la letra que quieras detectar");
        char letra = sc.next().charAt(0);

       int numeroCoincidencias= contarLetras(palabraTeclado,letra);
        System.out.println("Numero de coincidencias: "+numeroCoincidencias);
    }
    private static int contarLetras(String palabraTeclado, char letra) {
        int contadorCoincidencias= 0;
        for (int i = 0; i < palabraTeclado.length(); i++) {
            if (palabraTeclado.charAt(i) == letra) {
                contadorCoincidencias++;

            }
        }
        return contadorCoincidencias;
    }
}