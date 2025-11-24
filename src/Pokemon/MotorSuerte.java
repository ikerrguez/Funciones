package Pokemon;

import java.util.Random;

public class MotorSuerte {
    private Random random = new Random();

    public int tirarDado() {
        return random.nextInt(6) + 1;
    }

    public String generarAparicion() {
        int prob = random.nextInt(100) + 1; // 1 a 100

        if (prob <= 10) {
            return "Pikachu";
        } else if (prob <= 50) { // hasta 50 = 10% + 40%
            return "Pidgey";
        } else {
            return "Rattata"; // resto (50%)
        }
    }

    public int calculoCaptura(String tipoBall) {
        switch (tipoBall.toLowerCase()) {
            case "pokeball":
                return 30;
            case "superball":
                return 50;
            default:
                return 0;
        }
    }

    public int generarRandom100() {
        return random.nextInt(100) + 1;
    }
}
