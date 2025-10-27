package s4;

import java.util.Random;

public class CaminoRepetido {
    static int numeroNodos;
    static String[] vectorNodos;
    static int[][] mPesos;
    static int origen;
    static int destino;
    static int[] camino;
    static int costeAcumulado;
    static int longitud;
    static boolean flagcamino;

    public static void main(String arg[]) {
        numeroNodos = Integer.parseInt(arg[0]);
        vectorNodos = new String[numeroNodos];
        nombreNodos();

        origen = 0;
        destino = numeroNodos - 1;

        mPesos = new int[numeroNodos][numeroNodos];
        rellenarPesos();

        // Iniciar el arreglo de camino con un tamaño suficiente
        camino = new int[numeroNodos];
        camino[0] = origen;
        costeAcumulado = 0;
        longitud = 0;
        flagcamino = false;
        
        // Llamada a la función de backtracking
        backtracking(origen);
        
        if (!flagcamino) {
            System.out.println("No se ha encontrado camino");
        }
    }

    private static void nombreNodos() {
        System.out.println("Los nombres de los nodos de mi grafo son: ");
        for (int i = 0; i < numeroNodos; i++) {
            vectorNodos[i] = "Nodo" + i;
            System.out.print(vectorNodos[i] + " ");
        }
        System.out.println();
    }

    private static void rellenarPesos() {
        System.out.println("Muestro como se encuentra la matriz de pesos inicialmente: ");
        Random rand = new Random();
        for (int i = 0; i < numeroNodos; i++) {
            for (int j = 0; j < numeroNodos; j++) {
                if (i != j) {
                    int opcion = rand.nextInt(2);
                    if (opcion == 1) { // Lo tomo como que es positivo
                        mPesos[i][j] = 10 + rand.nextInt(90); // 10 + [0,89]
                    } else {
                        mPesos[i][j] = -99 + rand.nextInt(90); // -99 + [0,89]
                    }
                }
                System.out.print(mPesos[i][j] + " ");
            }
            System.out.println();
        }
    }

    private static void backtracking(int actual) {
        if (flagcamino) return;

        // Verificar si hemos llegado al destino y el coste es válido
        if (actual == destino && longitud == numeroNodos - 1) {
            if (Math.abs(costeAcumulado) <= 99) {
                flagcamino = true;
                System.out.println("\nCamino encontrado:");
                for (int l = 0; l <= longitud; l++) {
                    System.out.print(vectorNodos[camino[l]] + " ** ");
                }
                System.out.println("\nCOSTE = " + costeAcumulado);
            }
            return;
        }

        // Recorrer los nodos posibles sin restricciones sobre los repetidos
        for (int j = 0; j < numeroNodos; j++) {
            int nuevoCoste = costeAcumulado + mPesos[actual][j];
            costeAcumulado = nuevoCoste;

            // Verificar que no se exceda el tamaño del arreglo camino[]
            if (longitud < camino.length - 1) {
                longitud++;
                camino[longitud] = j;
                backtracking(j);  // Llamada recursiva
                longitud--;
                costeAcumulado -= mPesos[actual][j];
            }
        }
    }
}
