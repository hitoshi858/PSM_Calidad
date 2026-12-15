package ahorcado;

/**
 * Dibujo en ASCII del ahorcado según el número de fallos (0 a 6).
 */
public final class DibujoAhorcado {

    private static final String[] ETAPAS = {
            // 0 fallos
            "  +---+\n  |   |\n      |\n      |\n      |\n      |\n=========",
            // 1: cabeza
            "  +---+\n  |   |\n  O   |\n      |\n      |\n      |\n=========",
            // 2: cuerpo
            "  +---+\n  |   |\n  O   |\n  |   |\n      |\n      |\n=========",
            // 3: brazo izquierdo
            "  +---+\n  |   |\n  O   |\n /|   |\n      |\n      |\n=========",
            // 4: brazo derecho
            "  +---+\n  |   |\n  O   |\n /|\\  |\n      |\n      |\n=========",
            // 5: pierna izquierda
            "  +---+\n  |   |\n  O   |\n /|\\  |\n /    |\n      |\n=========",
            // 6: pierna derecha
            "  +---+\n  |   |\n  O   |\n /|\\  |\n / \\  |\n      |\n========="
    };

    private DibujoAhorcado() {
    }

    public static String dibujar(int fallos) {
        if (fallos < 0 || fallos >= ETAPAS.length) {
            throw new IllegalArgumentException("Número de fallos fuera de rango: " + fallos);
        }
        return ETAPAS[fallos];
    }
}
