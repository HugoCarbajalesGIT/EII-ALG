package s6_2.RyP;

public class RamificaYPodaTiempos {

    public static void main(String[] arg) {
        for (int tam = 20; tam < 200000; tam += 5) {
            long tiempoAcum = 0;
            RamificaYPoda problema = new RamificaYPoda(false); 
            for (int i = 0; i < 100; i++) {
            	//System.out.print(i + " ");
                long startTime = System.currentTimeMillis();
                problema.ramificaYPoda(new CaminoNuloRyP(tam)); 
                
                long endTime = System.currentTimeMillis();
                tiempoAcum += (endTime - startTime); 
            }
            //System.out.println();

            double tiempoMedio = tiempoAcum / 100.0;
            System.out.println("n = " + tam + ", Tiempo medio: " + tiempoMedio + " ms");
        }
    }
}