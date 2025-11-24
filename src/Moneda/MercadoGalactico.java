package Moneda;

import java.util.Scanner;

public class MercadoGalactico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Conversor.mostrarTasasDeCambio();

        System.out.print("¿Cuántos euros tienes? ");
        double euros = sc.nextDouble();

        double creditos = Conversor.eurosACreditos(euros);
        System.out.println("Tienes " + creditos + " Créditos Galácticos.");

        double precioNave = 500;
        System.out.println("La nave cuesta " + precioNave + " Créditos.");

        if (Conversor.validarCompra(precioNave, creditos)) {
            System.out.println("Compra realizada con éxito. Disfuta tu nave.");
        } else {
            System.out.println("No tienes suficientes créditos para comprar la nave.");
        }

    }
}
