package s4;

import java.util.Random;

public class CaminoNuloSinPrint {
	 int numeroNodos;
	 String [] vectorNodos;
	 int [] []  mPesos;
	 int origen; 
	 int destino; 
	 boolean [] visitados;
	 int [] camino;
	 int costeAcumulado;
	 int longitud; 
	 boolean flagcamino;
	

	 public static void main(int num) {
	        CaminoNuloSinPrint cn = new CaminoNuloSinPrint();
	        cn.numeroNodos = num;
	        cn.vectorNodos = new String[cn.numeroNodos];
	        cn.nombreNodos();

	        cn.origen = 0;
	        cn.destino = cn.numeroNodos - 1;

	        cn.mPesos = new int[cn.numeroNodos][cn.numeroNodos];
	        cn.rellenarPesos();

	        cn.visitados = new boolean[cn.numeroNodos];
	        cn.rellenarVisitados();

	        cn.camino = new int[cn.numeroNodos];
	        cn.camino[0] = cn.origen;
	        cn.costeAcumulado = 0;
	        cn.longitud = 0;
	        cn.flagcamino = false;

	        cn.backtracking(cn.origen);

	        if (!cn.flagcamino) {
	             //System.out.println("No se ha encontrado camino");
	        }
	    }


private  void rellenarVisitados() {
	for(int i=0;i<numeroNodos;i++) {
		if(i==origen) {
			visitados[origen]=true;
		}else {
			visitados[i]=false;
		}
	}
	
}


private  void nombreNodos() {
	//System.out.println("Los nombres de los nodos de mi grafo son: ");
	for(int i=0;i<numeroNodos;i++) {
		vectorNodos[i]="Nodo"+i;
		//System.out.print(vectorNodos[i]+ " "); 
	}
	//System.out.println();
}

private  void rellenarPesos() {
	//System.out.println("Muestro como se encuentra la matriz de pesos inicialmente: ");
	Random rand= new Random();
	for(int i=0;i<numeroNodos;i++) {
		for(int j=0;j<numeroNodos;j++) {
			if(i!=j) {
				int opcion=rand.nextInt(2);
				if(opcion==1) { //Lo tomare como que es positivo
					mPesos[i][j]=10+rand.nextInt(90); //10 + [0,89]
				}else {
					mPesos[i][j]=-99+ rand.nextInt(90);
				}
			}
			//System.out.print(mPesos[i][j]+ " "); 
		}
		//System.out.println();
	}
}

private void backtracking(int actual) {
    if (flagcamino) return;

    if (actual == destino && longitud == numeroNodos - 1) {
        if (Math.abs(costeAcumulado) <= 99) {
        	flagcamino = true;
            //System.out.println("Camino Nulo encontrado:");
            for (int i = 0; i <= longitud; i++) {
            	//System.out.print(vectorNodos[camino[l]] + " ** ");
            }
           //System.out.println("\nCOSTE = " + costeAcumulado);
        }
        return;
    }

    for (int j = 0; j < numeroNodos; j++) {
        if (!visitados[j]) {
            int nuevoCoste = costeAcumulado + mPesos[actual][j];
            costeAcumulado = nuevoCoste;
            longitud++;
            visitados[j] = true;
            camino[longitud] = j;
            backtracking(j);
            visitados[j] = false;
            longitud--;
            costeAcumulado -= mPesos[actual][j];
        }
    }
}
}// de clase





