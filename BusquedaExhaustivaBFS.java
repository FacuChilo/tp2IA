import java.util.*;

public class BusquedaExhaustivaBFS {

    // Simula el sensor que "palpa" si la posición es correcta.
    // En un caso real, esto vendría de una cámara, sensor de proximidad
    // o sistema de visión artificial.
    public static boolean esPosicionCorrecta(int posicionActual, int posicionObjetivo) {
        return posicionActual == posicionObjetivo;
    }

    public static void busquedaPrimeroEnAnchura(int posicionInicio, int posicionObjetivo, int deltaH, int maxPasos) {
        Queue<Integer> cola = new LinkedList<>();
        Set<Integer> visitados = new HashSet<>();

        cola.add(posicionInicio);
        visitados.add(posicionInicio);

        int nivel = 0;

        while (!cola.isEmpty() && nivel <= maxPasos) {
            int tamañoNivel = cola.size();

            for (int i = 0; i < tamañoNivel; i++) {
                int posicionActual = cola.poll();

                System.out.println("Palpando posición: " + posicionActual);

                if (esPosicionCorrecta(posicionActual, posicionObjetivo)) {
                    System.out.println("Posición A encontrada en: " + posicionActual);
                    return;
                }

                int izquierda = posicionActual - deltaH;
                int derecha = posicionActual + deltaH;

                if (!visitados.contains(izquierda)) {
                    cola.add(izquierda);
                    visitados.add(izquierda);
                    System.out.println("Explorando izquierda: " + izquierda);
                }

                if (!visitados.contains(derecha)) {
                    cola.add(derecha);
                    visitados.add(derecha);
                    System.out.println("Explorando derecha: " + derecha);
                }
            }

            nivel++;
        }

        System.out.println("No se encontró una posición válida dentro del límite de búsqueda.");
    }

    public static void main(String[] args) {
        int posicionInicio = 0;      // B
        int posicionObjetivo = 3;    // A, desconocida para el robot
        int deltaH = 1;              // incremento horizontal
        int maxPasos = 10;           // límite de seguridad

        busquedaPrimeroEnAnchura(posicionInicio, posicionObjetivo, deltaH, maxPasos);
    }
}