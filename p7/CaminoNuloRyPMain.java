package s6_2.RyP;

public class CaminoNuloRyPMain {
    public static void main(String[] args) {
    	 if (args.length == 0) {
             System.err.println("ERROR: Debes indicar el tamaño del grafo como argumento.");
             System.exit(1);
         }
    	 
        System.out.println("Buscando el primer camino entre nodos con Ramificación y Poda");
        
        RamificaYPoda problema = new RamificaYPoda(true); 
        int tamaño=Integer.parseInt(args[0]);
        
        problema.ramificaYPoda(new CaminoNuloRyP(tamaño)); 
        
        //Solución final
        System.out.println("Primer camino encontrado:");
        System.out.println(problema.getPrimeraSolucion());

        if (RamificaYPoda.TRAZA)
            problema.mostrarTrazaSolucion(); 
    }
}
