package ahorcado;

import java.util.Scanner;

/**
 * Punto de entrada del juego del ahorcado en consola.
 */
public class Main {

    public static void main(String[] args) {
        Partida partida = new Partida(new SelectorPalabras().seleccionar());
        Scanner entrada = new Scanner(System.in);

        System.out.println("=== JUEGO DEL AHORCADO ===");
        System.out.println("Palabra (" + partida.getPalabra().length() + " letras), "
                + Partida.MAX_FALLOS + " fallos como máximo");

        while (!partida.haTerminado()) {
            mostrarEstado(partida);
            System.out.print("Introduce una letra: ");
            if (!entrada.hasNextLine()) {
                return;
            }
            String linea = entrada.nextLine().trim();

            if (linea.length() != 1 || !Character.isLetter(linea.charAt(0))) {
                System.out.println("Entrada no válida: introduce una sola letra.");
                continue;
            }

            if (partida.intentarLetra(linea.charAt(0))) {
                System.out.println("¡Bien! La letra está en la palabra.");
            } else {
                System.out.println("La letra no está en la palabra.");
            }
        }

        mostrarEstado(partida);
        System.out.println();
        if (partida.haGanado()) {
            System.out.println("¡VICTORIA! Has adivinado la palabra " + partida.getPalabra()
                    + " con " + partida.getFallos() + " fallo(s).");
        } else {
            System.out.println("DERROTA. Has agotado los " + Partida.MAX_FALLOS
                    + " intentos. La palabra era " + partida.getPalabra() + ".");
        }
    }

    private static void mostrarEstado(Partida partida) {
        System.out.println();
        System.out.println(DibujoAhorcado.dibujar(partida.getFallos()));
        System.out.println("Palabra: " + partida.getPalabraOculta());
        System.out.println("Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS
                + "  Letras falladas: " + partida.getLetrasFalladas());
    }
}
