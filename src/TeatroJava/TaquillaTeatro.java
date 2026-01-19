package TeatroJava;

import java.util.Scanner;

public class TaquillaTeatro {
    public static void main(String[] args) {

        char[][] matriz = new char[5][5];
        int opcion;
        GestorSala.inicializarMatriz(matriz);
        do {
            System.out.println("MENÚ TAQUILLA");
            System.out.println("Elige una opción");
            System.out.println("1. Ver sala");
            System.out.println("2. Reservar butaca");
            System.out.println("3. Salir");
            Scanner sc = new Scanner(System.in);
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    GestorSala.mostrarSala(matriz);
                    break;

                case 2:
                    System.out.println("Introduce la fila");
                    int fila = sc.nextInt();
                    System.out.println("Introduce la columna");
                    int columna = sc.nextInt();

                    boolean reserva=GestorSala.reservarAsiento(matriz, fila, columna);
                    if (reserva==true){
                        System.out.println("Asiento reservado con éxito");
                    }else{
                        System.out.println("Este asiento ya está ocupado");
                    }
                    break;

                case 3:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 3);
    }
}
