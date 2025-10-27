package s4;

import java.util.Random;

public class CaminoNulo {
	static int numeroNodos;
	static String [] vectorNodos;
	static int [] []  mPesos;
	static int origen; 
	static int destino; 
	static boolean [] visitados;
	static int [] camino;
	static int costeAcumulado;
	static int longitud;
	static boolean flagcamino;
	
	//Si me piden el mejor camino
	static int mejorCoste = Integer.MAX_VALUE;
	static int[] mejorCamino;
	
	//Si me piden el peor
	static int peorCoste = Integer.MIN_VALUE;
	static int[] peorCamino;
	

public static void main(String arg[]) 
{
	numeroNodos=Integer.parseInt(arg[0]); 
	vectorNodos=new String[numeroNodos];
	nombreNodos();
	
	origen=0;
	destino=numeroNodos-1;
	
	mPesos=new int [numeroNodos][numeroNodos];
	rellenarPesos();
	
	visitados=new boolean [numeroNodos];
	rellenarVisitados();
	
	camino=new int [numeroNodos];
	camino[0]=origen;
	costeAcumulado=0;
	longitud=0;
	flagcamino=false;
	//backtrackingTodosCaminos(origen); //Si quiero todos los caminos posibles
	
//	mejorCamino = new int[numeroNodos]; //Si me piden el mejor camino
//	backtrackingMejor(origen);
//	if (mejorCoste != Integer.MAX_VALUE) {
//	    System.out.println("\nMejor camino encontrado:");
//	    for (int i = 0; i < numeroNodos; i++) {
//	        System.out.print(vectorNodos[mejorCamino[i]] + " ** ");
//	    }
//	    System.out.println("\nCOSTE = " + mejorCoste);
//	} else {
//	    System.out.println("No se ha encontrado camino válido dentro del rango [-99,99].");
//	}
	
//	peorCamino = new int[numeroNodos];
//	backtrackingpPeor(origen);
//	if (peorCoste != Integer.MIN_VALUE) {
//	    System.out.println("\nPeor camino encontrado:");
//	    for (int i = 0; i < numeroNodos; i++) {
//	        System.out.print(vectorNodos[peorCamino[i]] + " ** ");
//	    }
//	    System.out.println("\nCOSTE = " + peorCoste);
//	} else {
//	    System.out.println("No se ha encontrado camino válido dentro del rango [-99,99].");
//	}

	//backtrackingNoTodosNodos(origen);
	
	backtracking(origen);
	if (!flagcamino) {
		System.out.println("No se ha encontrado camino");
	}
	
}


private static void rellenarVisitados() {
	for(int i=0;i<numeroNodos;i++) {
		if(i==origen) {
			visitados[origen]=true;
		}else {
			visitados[i]=false;
		}
	}
	
}


private static void nombreNodos() {
	System.out.println("Los nombres de los nodos de mi grafo son: ");
	for(int i=0;i<numeroNodos;i++) {
		vectorNodos[i]="Nodo"+i;
		System.out.print(vectorNodos[i]+ " "); 
	}
	System.out.println();
}

private static void rellenarPesos() {
	System.out.println("Muestro como se encuentra la matriz de pesos inicialmente: ");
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
			System.out.print(mPesos[i][j]+ " "); 
		}
		System.out.println();
	}
}
private static void rellenarPesosNoDirigido() {
    System.out.println("Muestro como se encuentra la matriz de pesos inicialmente: ");
    Random rand = new Random();

    for (int i = 0; i < numeroNodos; i++) {
        for (int j = i; j < numeroNodos; j++) {
            if (i == j) {
                mPesos[i][j] = 0; // O dejarlo en 0 o sin sentido, según cómo trates los bucles
            } else {
                int opcion = rand.nextInt(2);
                int peso;
                if (opcion == 1) {
                    peso = 10 + rand.nextInt(90); // [10, 99]
                } else {
                    peso = -99 + rand.nextInt(90); // [-99, -10]
                }
                mPesos[i][j] = peso;
                mPesos[j][i] = peso; // simétrico
            }
        }
    }

    // Mostrar la matriz
    for (int i = 0; i < numeroNodos; i++) {
        for (int j = 0; j < numeroNodos; j++) {
            System.out.print(mPesos[i][j] + " ");
        }
        System.out.println();
    }
}


private static void backtracking(int actual) {
	if(flagcamino)return;
	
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
}//backtracking

private static void backtrackingMod1(int actual) {
	if(flagcamino)return;
	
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
    // Limitar longitud máxima: si ya tenemos n-1 aristas y no estamos en destino, no continuar
    if (longitud >= numeroNodos - 1) return;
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
}//backtracking
private static void backtrackingTodosCaminos(int actual) {
    // Caso base: estamos en el destino y la longitud es la correcta
    if (actual == destino && longitud == numeroNodos - 1) {
        if (Math.abs(costeAcumulado) <= 99) {
            System.out.println("\nCamino válido encontrado:");
            for (int l = 0; l <= longitud; l++) {
                System.out.print(vectorNodos[camino[l]] + " ** ");
            }
            System.out.println("\nCOSTE = " + costeAcumulado);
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

            backtrackingTodosCaminos(j);

            visitados[j] = false;
            longitud--;
            costeAcumulado -= mPesos[actual][j];
        }
    }
}
private static void backtrackingMejor(int actual) {
    if (actual == destino && longitud == numeroNodos - 1) {
        if (Math.abs(costeAcumulado) <= 99) {
            if (Math.abs(costeAcumulado) < Math.abs(mejorCoste)) {
                mejorCoste = costeAcumulado;
                System.arraycopy(camino, 0, mejorCamino, 0, numeroNodos);
            }
        }
        return;
    }

    if (longitud >= numeroNodos - 1) return;

    for (int j = 0; j < numeroNodos; j++) {
        if (!visitados[j]) {
            int nuevoCoste = costeAcumulado + mPesos[actual][j];
            costeAcumulado = nuevoCoste;
            longitud++;
            visitados[j] = true;
            camino[longitud] = j;

            backtrackingMejor(j);

            visitados[j] = false;
            longitud--;
            costeAcumulado -= mPesos[actual][j];
        }
    }
}

private static void backtrackingpPeor(int actual) {
    if (actual == destino && longitud == numeroNodos - 1) {
        if (Math.abs(costeAcumulado) <= 99) {
            if (Math.abs(costeAcumulado) > Math.abs(peorCoste)) {
                peorCoste = costeAcumulado;
                System.arraycopy(camino, 0, peorCamino, 0, numeroNodos);
            }
        }
        return;
    }

    if (longitud >= numeroNodos - 1) return;

    for (int j = 0; j < numeroNodos; j++) {
        if (!visitados[j]) {
            int nuevoCoste = costeAcumulado + mPesos[actual][j];
            costeAcumulado = nuevoCoste;
            longitud++;
            visitados[j] = true;
            camino[longitud] = j;

            backtrackingpPeor(j);

            visitados[j] = false;
            longitud--;
            costeAcumulado -= mPesos[actual][j];
        }
    }
}

//Para permitir caminos que no pasen por todos los nodos 
//(es decir, caminos simples más cortos que incluyan el origen y destino 
//y cuyo coste esté dentro de [-99, 99]
private static void backtrackingNoTodosNodos(int actual) {
    if (actual == destino && longitud >= 1) {
        if (Math.abs(costeAcumulado) <= 99) {
            System.out.println("\nCamino encontrado:");
            for (int l = 0; l <= longitud; l++) {
                System.out.print(vectorNodos[camino[l]] + " ** ");
            }
            System.out.println("\nCOSTE = " + costeAcumulado);
        }
        // No return; seguir buscando otros caminos
    }

    if (longitud >= numeroNodos - 1) return; // ya no caben más nodos sin repetir

    for (int j = 0; j < numeroNodos; j++) {
        if (!visitados[j]) {
            int nuevoCoste = costeAcumulado + mPesos[actual][j];
            costeAcumulado = nuevoCoste;
            longitud++;
            visitados[j] = true;
            camino[longitud] = j;

            backtrackingNoTodosNodos(j);

            visitados[j] = false;
            longitud--;
            costeAcumulado -= mPesos[actual][j];
        }
    }
}

} // de clase





