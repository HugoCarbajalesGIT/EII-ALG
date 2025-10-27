package s6_2.RyP;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

public class CaminoNuloRyP extends Estado {
    private static int n;
    protected static int[][] costes;

    private int[] solParcial;
    private boolean[] nodoVisitado;

    private static final int tolerancia = 99;
    private static final int costeObjetivo = 0;
    
    public CaminoNuloRyP(int tamaño) {
        super();
        n = tamaño;
        solParcial = new int[n];
        nodoVisitado = new boolean[n];
        Arrays.fill(solParcial, -1);

        Random rand = new Random();
        //Inicializar la matriz de costes con valores aleatorios
        costes = new int[n][n];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                if (i != j) {
                    int opcion = rand.nextInt(2);
                    if(opcion == 1) {
                        costes[i][j] = 10 + rand.nextInt(90); 
                    } else {
                        costes[i][j] = -99 + rand.nextInt(90);
                    }
                }
            }
        }
        solParcial[0] = 0;
        nodoVisitado[0] = true;
        profundidad = 1;
        calcularValorHeuristico();
    }

    public CaminoNuloRyP(CaminoNuloRyP padre, int nodo) {
        super();
        solParcial = Arrays.copyOf(padre.solParcial, n);
        nodoVisitado = Arrays.copyOf(padre.nodoVisitado, n);
        profundidad = padre.profundidad;
        idPadre = padre.getId();

        solParcial[profundidad] = nodo;
        nodoVisitado[nodo] = true;
        profundidad++;

        calcularValorHeuristico();
    }

    @Override
    public void calcularValorHeuristico() {
        valorHeuristico = 0;
        for (int i = 0; i < profundidad - 1; i++) {
            valorHeuristico += costes[solParcial[i]][solParcial[i + 1]];
        }
    }

    @Override
    public ArrayList<Estado> expandir() {
        ArrayList<Estado> listaHijos = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!nodoVisitado[i]) {
                int nuevoCoste = valorHeuristico + costes[solParcial[profundidad - 1]][i];
                if (Math.abs(nuevoCoste - costeObjetivo) <= tolerancia) {
                    listaHijos.add(new CaminoNuloRyP(this, i));
                }
            }
        }
        return listaHijos;
    }

    @Override
    public boolean solucion() {
        //La solución es válida si hemos visitado todos los nodos y el coste es el objetivo con la tolerancia
        return profundidad == n && Math.abs(valorHeuristico - costeObjetivo) <= tolerancia;
    }

    @Override
    public int valorInicialPoda() {
        return Integer.MAX_VALUE;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Solución parcial: ");
        for (int i = 0; i < solParcial.length; i++) {
            if (solParcial[i] != -1)
                sb.append(solParcial[i]).append(" ");
            else
                sb.append("X ");
        }
        sb.append("\nValor heurístico: ").append(valorHeuristico);
        return sb.toString();
    }
}
