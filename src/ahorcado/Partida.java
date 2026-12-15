package ahorcado;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Estado de una partida del ahorcado.
 */
public class Partida {

    public static final int MAX_FALLOS = 6;

    private final String palabra;
    private final Set<Character> letrasAcertadas = new LinkedHashSet<>();
    private final Set<Character> letrasFalladas = new LinkedHashSet<>();
    private int fallos;

    public Partida(String palabra) {
        if (palabra == null || palabra.isBlank()) {
            throw new IllegalArgumentException("La palabra no puede estar vacía");
        }
        this.palabra = palabra.trim().toUpperCase();
    }

    public String getPalabra() {
        return palabra;
    }

    /**
     * Procesa una letra introducida por el jugador.
     *
     * @return true si la letra aparece en la palabra
     */
    public boolean intentarLetra(char letra) {
        if (!Character.isLetter(letra)) {
            throw new IllegalArgumentException("Debe introducir una letra");
        }
        char mayuscula = Character.toUpperCase(letra);
        if (palabra.indexOf(mayuscula) >= 0) {
            letrasAcertadas.add(mayuscula);
            return true;
        }
        if (fallos < MAX_FALLOS) {
            fallos++;
        }
        letrasFalladas.add(mayuscula);
        return false;
    }

    public int getFallos() {
        return fallos;
    }

    public int getIntentosRestantes() {
        return MAX_FALLOS - fallos;
    }

    public Set<Character> getLetrasFalladas() {
        return Collections.unmodifiableSet(letrasFalladas);
    }

    /**
     * @return true cuando se ha alcanzado el máximo de intentos fallidos
     */
    public boolean intentosAgotados() {
        return fallos >= MAX_FALLOS;
    }

    /**
     * @return true cuando todas las letras de la palabra han sido acertadas
     */
    public boolean palabraCompleta() {
        for (int i = 0; i < palabra.length(); i++) {
            if (!letrasAcertadas.contains(palabra.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    /**
     * @return true si la partida ha acabado, por victoria o por derrota
     */
    public boolean haTerminado() {
        return haGanado() || haPerdido();
    }

    /**
     * @return true si se ha adivinado la palabra
     */
    public boolean haGanado() {
        return palabraCompleta();
    }

    /**
     * @return true si se han agotado los intentos sin adivinar la palabra
     */
    public boolean haPerdido() {
        return intentosAgotados() && !palabraCompleta();
    }

    /**
     * Representa la palabra mostrando las letras acertadas en todas sus
     * posiciones y un guion en las demás, separados por espacios.
     * Ejemplo: "JAVA" tras acertar la A -> "_ A _ A"
     */
    public String getPalabraOculta() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabra.length(); i++) {
            if (i > 0) {
                sb.append(' ');
            }
            char c = palabra.charAt(i);
            sb.append(letrasAcertadas.contains(c) ? c : '_');
        }
        return sb.toString();
    }
}
