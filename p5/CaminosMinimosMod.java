package p5;

import java.util.Random;
import java.io.*;

public class CaminosMinimosMod {
    static int n; // Número de nodos del grafo
    static double p1; // Probabilidad de que exista una arista entre dos nodos
    static int pesoMin, pesoMax; // Valores de peso mínimo y máximo para las aristas
    static String[] v; // Vector de nombres de nodos
    static int[][] pesos; // Matriz de pesos de las aristas
    static int[][] costes; // Matriz de costes mínimos de los caminos (calculados por Floyd-Warshall)
    static int[][] escalas; // Matriz de escalas para reconstruir los caminos mínimos (Floyd-Warshall)

    public static void main(String[] args) throws IOException {
        // Verificación de argumentos pasados por consola: n, p1, pesoMin, pesoMax
        if (args.length < 4) {
            System.out.println("Uso: java CaminosMinimosMod <n> <p1> <pesoMin> <pesoMax>");
            return;
        }

        // Asignación de valores a las variables globales desde los argumentos
        n = Integer.parseInt(args[0]);
        p1 = Double.parseDouble(args[1]);
        pesoMin = Integer.parseInt(args[2]);
        pesoMax = Integer.parseInt(args[3]);

        v = new String[n]; // Inicializa el vector de nodos con n nodos
        for (int i = 0; i < n; i++) v[i] = "NODO" + i; // Asigna nombres a los nodos

        // Inicialización de matrices
        pesos = new int[n][n]; // Matriz de pesos de las aristas
        costes = new int[n][n]; // Matriz de costes de los caminos mínimos
        escalas = new int[n][n]; // Matriz de escalas para la reconstrucción de caminos

        // Generación de pesos aleatorios para las aristas del grafo
        rellenaPesosAleatorios(pesos, p1, pesoMin, pesoMax);

        // Aplicación del algoritmo de Floyd-Warshall para calcular los caminos mínimos
        floyd(pesos, costes, escalas);

        // Guardar los resultados en un archivo de texto
        try (PrintWriter writer = new PrintWriter("caminos_minimos.txt")) {
            // Recorre todos los pares de nodos para escribir los caminos mínimos en el archivo
            for (int origen = 0; origen < n; origen++) {
                for (int destino = 0; destino < n; destino++) {
                    if (origen != destino) { // Solo se consideran los pares de nodos diferentes
                        writer.print("DESDE " + v[origen] + " HASTA " + v[destino] + " = ");
                        // Si no hay camino entre los nodos, se indica
                        if (costes[origen][destino] == 1000000) {
                            writer.println("NO HAY CAMINO");
                        } else {
                            writer.print(v[origen] + "--> ");
                            // Escribe el camino mínimo desde el nodo origen hasta el destino
                            escribirTrayectoria(writer, v, escalas, origen, destino);
                            writer.println(v[destino]);
                            // Escribe el coste mínimo del camino
                            writer.println("COSTE MINIMO = " + costes[origen][destino]);
                        }
                        writer.println("**************");
                    }
                }
            }
        }

        System.out.println("Resultados guardados en caminos_minimos.txt");
    }

    // Rellena la matriz de pesos con valores aleatorios según la probabilidad p1 y los límites de peso
    static void rellenaPesosAleatorios(int[][] w, double p1, int pesoMin, int pesoMax) {
        Random r = new Random();
        for (int i = 0; i < w.length; i++) {
            for (int j = 0; j < w.length; j++) {
                // No se permite un bucle (mismo nodo de origen y destino)
                if (i == j || r.nextDouble() > p1) {
                    w[i][j] = 1000000; // No hay arista entre i y j
                } else {
                    // Genera un peso aleatorio entre pesoMin y pesoMax
                    w[i][j] = pesoMin + r.nextInt(pesoMax - pesoMin + 1);
                }
            }
        }
    }

    // Algoritmo de Floyd-Warshall para calcular los costes mínimos y las escalas
    static void floyd(int[][] pesos, int[][] costes, int[][] escalas) {
        int n = pesos.length;
        // Inicializa las matrices de costes y escalas
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                costes[i][j] = pesos[i][j];
                escalas[i][j] = -1; // Sin escala al principio
            }
        }

        // Aplica el algoritmo de Floyd-Warshall
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    // Si encontramos un camino más corto a través del nodo k, actualizamos
                    if (costes[i][k] + costes[k][j] < costes[i][j]) {
                        costes[i][j] = costes[i][k] + costes[k][j];
                        escalas[i][j] = k; // Guardamos el nodo k como "intermedio" para el camino
                    }
                }
            }
        }
    }

    // Método recursivo para escribir la trayectoria desde el nodo origen hasta el destino
    static void escribirTrayectoria(PrintWriter writer, String[] v, int[][] escalas, int i, int j) {
        if (escalas[i][j] != -1) {
            int k = escalas[i][j];
            escribirTrayectoria(writer, v, escalas, i, k); // Escribe el camino desde i hasta k
            writer.print(v[k] + "-->");
            escribirTrayectoria(writer, v, escalas, k, j); // Escribe el camino desde k hasta j
        }
    }
}
