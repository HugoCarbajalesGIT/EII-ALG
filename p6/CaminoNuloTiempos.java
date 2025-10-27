package s4;

public class CaminoNuloTiempos {

    public static void main(String[] arg) {
        for (int tam = 20; tam < 200000; tam += 5) {
            long tiempoAcum = 0;

            for (int i = 0; i < 100; i++) {
                long startTime = System.currentTimeMillis();
                CaminoNuloSinPrint.main(tam);
                long endTime = System.currentTimeMillis();
                tiempoAcum += (endTime - startTime); 
            }

            double tiempoMedio = tiempoAcum / 100.0;
            System.out.println("n = " + tam + ", Tiempo medio: " + tiempoMedio + " ms");
        }
    }
}

