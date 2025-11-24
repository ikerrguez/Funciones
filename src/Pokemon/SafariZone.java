package Pokemon;

import java.util.Scanner;

public class SafariZone {
    static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        MotorSuerte motor = new MotorSuerte();

        System.out.println("🌿 Bienvenido a la Safari Zone Pokémon 🌿");
        System.out.println("Caminas por la hierba alta...");

        // 1. Aparece Pokémon
        String pokemon = motor.generarAparicion();
        System.out.println("¡Ha aparecido un " + pokemon + "!");

        // 2. Elegir Ball
        System.out.print("¿Qué Ball quieres usar? (Pokeball / Superball): ");
        String ball = sc.nextLine().trim();

        int prob = motor.calculoCaptura(ball);

        // Validar
        if (prob == 0) {
            System.out.println("⚠️ Ball no válida. El Pokémon escapó...");
            sc.close();
            return;
        }

        System.out.println("Probabilidad de captura: " + prob + "%");

        // 3. Generar RNG para captura
        int rng = motor.generarRandom100();
        System.out.println("Número generado: " + rng);

        if (rng <= prob) {
            System.out.println("🔥 ¡Capturaste a " + pokemon + "! 🔥");
        } else {
            System.out.println("💨 El " + pokemon + " escapó...");
        }

    }
}
