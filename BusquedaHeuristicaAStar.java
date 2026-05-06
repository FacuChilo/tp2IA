import java.util.*;

public class BusquedaHeuristicaAStar {

    // Nodo del espacio de estados
    static class Nodo {
        int x;              // posición horizontal
        double g;           // costo acumulado desde el inicio
        double h;           // heurística
        double f;           // g + h
        Nodo padre;

        Nodo(int x, double g, double h, Nodo padre) {
            this.x = x;
            this.g = g;
            this.h = h;
            this.f = g + h;
            this.padre = padre;
        }
    }

    // Heurística: distancia estimada hasta la meta
    // En un caso real podría incorporar relieve, inclinación, desalineación, etc.
    static double heuristica(int posicionActual, int posicionObjetivo) {
        return Math.abs(posicionObjetivo - posicionActual);
    }

    // Reconstruye el camino desde la meta hasta el inicio
    static List<Integer> reconstruirCamino(Nodo nodoMeta) {
        LinkedList<Integer> camino = new LinkedList<>();
        Nodo actual = nodoMeta;

        while (actual != null) {
            camino.addFirst(actual.x);
            actual = actual.padre;
        }
        return camino;
    }

    // A*
    static List<Integer> aStar(int inicio, int objetivo, int deltaH, int limiteBusqueda) {
        PriorityQueue<Nodo> abiertos = new PriorityQueue<>(Comparator.comparingDouble(n -> n.f));
        Map<Integer, Double> mejorG = new HashMap<>();
        Set<Integer> cerrados = new HashSet<>();

        Nodo nodoInicial = new Nodo(inicio, 0, heuristica(inicio, objetivo), null);
        abiertos.add(nodoInicial);
        mejorG.put(inicio, 0.0);

        while (!abiertos.isEmpty()) {
            Nodo actual = abiertos.poll();

            if (cerrados.contains(actual.x)) {
                continue;
            }

            cerrados.add(actual.x);

            System.out.println("Evaluando posición: " + actual.x +
                    " | g=" + actual.g + " h=" + actual.h + " f=" + actual.f);

            // Objetivo encontrado
            if (actual.x == objetivo) {
                return reconstruirCamino(actual);
            }

            // Generar vecinos: izquierda y derecha
            int izquierda = actual.x - deltaH;
            int derecha = actual.x + deltaH;

            // Explorar izquierda
            if (Math.abs(izquierda - inicio) <= limiteBusqueda) {
                double nuevoG = actual.g + deltaH;

                if (!mejorG.containsKey(izquierda) || nuevoG < mejorG.get(izquierda)) {
                    double nuevoH = heuristica(izquierda, objetivo);
                    Nodo vecino = new Nodo(izquierda, nuevoG, nuevoH, actual);
                    abiertos.add(vecino);
                    mejorG.put(izquierda, nuevoG);

                    System.out.println("  Generado vecino izquierdo: " + izquierda +
                            " | g=" + nuevoG + " h=" + nuevoH + " f=" + (nuevoG + nuevoH));
                }
            }

            // Explorar derecha
            if (Math.abs(derecha - inicio) <= limiteBusqueda) {
                double nuevoG = actual.g + deltaH;

                if (!mejorG.containsKey(derecha) || nuevoG < mejorG.get(derecha)) {
                    double nuevoH = heuristica(derecha, objetivo);
                    Nodo vecino = new Nodo(derecha, nuevoG, nuevoH, actual);
                    abiertos.add(vecino);
                    mejorG.put(derecha, nuevoG);

                    System.out.println("  Generado vecino derecho: " + derecha +
                            " | g=" + nuevoG + " h=" + nuevoH + " f=" + (nuevoG + nuevoH));
                }
            }
        }

        return Collections.emptyList();
    }

    public static void main(String[] args) {
        int inicio = 0;         // B
        int objetivo = 4;       // A (posición real buscada)
        int deltaH = 1;         // avance pequeño
        int limiteBusqueda = 10;

        List<Integer> camino = aStar(inicio, objetivo, deltaH, limiteBusqueda);

        if (camino.isEmpty()) {
            System.out.println("No se encontró la posición objetivo.");
        } else {
            System.out.println("\nCamino encontrado:");
            for (int pos : camino) {
                System.out.print(pos + " ");
            }
            System.out.println();
        }
    }
}