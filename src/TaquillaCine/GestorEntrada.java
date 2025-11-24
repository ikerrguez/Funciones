package TaquillaCine;

import java.util.Scanner;

public class GestorEntrada {
    public static final double PRECIO=10.0;
        public static double precio(){
            return PRECIO;
        }


    public static double calcularPrecioFinal(int edad, boolean esDiaEspectador) {
    if (edad > 65) {
        return PRECIO * 0.5;
    } else if (esDiaEspectador) {
        return PRECIO * 0.8;
    } else {
        return PRECIO;
        }
    }

    public static void imprimirTicket(String pelicula, int butaca, double precio) {
        System.out.println(pelicula);
        System.out.println(butaca);
        System.out.println(precio);
    }
}
