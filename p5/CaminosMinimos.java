package p5;

// CAMINOS MINIMOS EN UN GRAFO POR FLOYD-WARSHALL
// ES UNA SOLUCION POR PROGRAMACION DINAMICA

import java.util.Random;

public class CaminosMinimos
{
static int n;    // nodos del grafo, tama√±o del problema
static String[] v; // vector de nodos
static int[][] pesos; // matriz de pesos de aristas
static int[][] costes; // matriz de costes de caminos de Floyd
static int[][] escalas; // matriz para escalas para trayectorias de Floyd


public static void main(String arg[]) 
{
	n = 5;     // nodos grafo ejemplo
	v = new String[n];
	for (int i = 0; i < n; i++)
		v[i] = "NODO" + i;

	pesos= new int[n][n];
	costes= new int[n][n];
	escalas= new int[n][n];

	rellenaPesosAleatorios(pesos);   // pesos aristas grafo ejemplo
	System.out.println("MATRIZ DE PESOS ES:");
	escribeMatriz(pesos);

	floyd(pesos,costes,escalas);

	System.out.println("MATRIZ DE COSTES MINIMOS ES:");
	escribeMatriz(costes);

	System.out.println("MATRIZ ESCALAS ES:");
	escribeMatriz(escalas);
        System.out.println();
        System.out.println("CAMINOS MINIMOS EN EL GRAFO (entre todo par de nodos diferentes):");
	System.out.println();
	for (int origen=0; origen<=n-1; origen++ )
            for (int destino=0; destino<=n-1; destino++)
              if (origen!=destino)
                {
	        System.out.print("DESDE "+v[origen]+" HASTA "+ v[destino]+ " = " );
      	        caminoMinimo(v,pesos,costes,escalas,origen,destino);
		if (costes[origen][destino]<10000000)
		   System.out.println("COSTE MINIMO="+costes[origen][destino]);
		System.out.println("**************");
                }

}// de main


static void rellenaPesos(int[][] w)
/* carga la matriz de costes ejemplo */
{
	for (int i = 0; i < w.length; i++)
		for (int j = 0; j < w.length; j++)
			w[i][j] = 10000000;
	w[0][1] = 19;
	w[0][2]=  10;
	w[1][2]=  20;
	w[2][1] = 19;
	w[2][3] = 14;
	w[3][0] = 27;
	w[3][1] = 67;
        w[3][2]=  21;
	w[4][1]=  80;
}

static void rellenaPesosAleatorios(int[][] pesos)
// genera una matriz de pesos de aristas con valores aleatorios seg√∫n enunciado */
{
	Random r = new Random();
 
	for (int i = 0; i < pesos.length; i++)
		for (int j = 0; j < pesos.length; j++)
                    {
                      pesos[i][j]=10000000;
                      if (i!=j)
                       { int opc=r.nextInt(2);
		     	 if (opc==1)
                            pesos[i][j] = 10+r.nextInt(90);
	               }
                    }
}
static void rellenaPesosAleatoriosNoDirigidos(int[][] pesos)
/* Genera una matriz de pesos de aristas con valores aleatorios para un grafo no dirigido */
{
    Random r = new Random();

    for (int i = 0; i < pesos.length; i++) {
        for (int j = 0; j < pesos.length; j++) {
            // Si i == j no se puede haber arista (sin bucles)
            if (i != j) {
                pesos[i][j] = 10000000; // Inicializa sin conexiÛn (infinito)
                int opc = r.nextInt(2); // Genera un n˙mero aleatorio para decidir si hay arista o no
                if (opc == 1) {
                    // Si hay arista, asigna un peso aleatorio entre 10 y 99
                    int peso = 10 + r.nextInt(90);
                    pesos[i][j] = peso;
                    pesos[j][i] = peso; // La arista es simÈtrica, asignamos el mismo peso para i->j y j->i
                }
            }
        }
    }
}



static void escribeMatriz(int[][] a)
// imprime la matriz de costes 
{
	int n = a.length;
	for (int i = 0; i < n; i++) 
	{
		for (int j = 0; j < n; j++)
			if (a[i][j]==10000000)
                            System.out.print("NO  // ");
			else
			    System.out.print(a[i][j] + "  // ");
		System.out.println();
	}
	System.out.println();
}


static void floyd(int[][] pesos, int[][] costes, int[][] escalas)
// calculo a partir de la matriz de pesos de las matrices de costes minimos y la de escalas 
{
	int n = pesos.length;

	// inicializar la matriz de costes m√≠nimos
	// RELLENAR
	for(int i=0;i<n;i++) {
		for(int j=0;j<n;j++) {
			costes[i][j]=pesos[i][j];
		}
	}
	// inicializar la matriz de escalas
	// RELLENAR
	for(int i=0;i<n;i++) {
		for(int j=0;j<n;j++) {
			escalas[i][j]=-1;
		}
	}
	// Aplicar Floyd
	// RELLENAR TRIPLE FOR FLOYD
	for(int pivote=0;pivote<n;pivote++) {
		for(int i=0;i<n;i++) {
			for(int j=0;j<n;j++) {
				int orPiv=costes[i][pivote];
				int pivoteDest=costes[pivote][j];
				int suma=orPiv+pivoteDest;
				int directo=costes[i][j];
				if(suma<directo) {
					costes[i][j]=suma;
					escalas[i][j]=pivote;
				}
			}
		}
	}
}



static void caminoMinimo(String[]v,int[][]pesos,int[][]costes,int[][]escalas,int origen, int destino)
// calculo de la trayectoria del camino minimo entre origen y destino 
{
	// RELLENAR
	if(costes[origen][destino]==10000000) {
		System.out.print("NO HAY CAMINO\n");
	}else {
		System.out.print(v[origen] + "-->");
		trayectoria(v,escalas,origen,destino);
		System.out.print(v[destino]+"\n");
	}
}




static void trayectoria(String[]v,int[][] escalas,int i, int j)
// ayuda al metodo anterior a calcular recursivamente la trayectoria del camino minimo
{
	// RELLENAR
	if(escalas[i][j]!=-1) {
		int pivote=escalas[i][j];
		trayectoria(v,escalas,i,pivote);
		System.out.print(v[pivote] + "-->");
		trayectoria(v,escalas,pivote,j);
	}
	
}

}