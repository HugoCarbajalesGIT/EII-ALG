package p5;
import java.util.Random;

public class CaminosMinimosTiempos {
	static int n;    // nodos del grafo, tamaño del problema
	static String[] v; // vector de nodos
	static int[][] pesos; // matriz de pesos de aristas
	static int[][] costes; // matriz de costes de caminos de Floyd
	static int[][] escalas; // matriz para escalas para trayectorias de Floyd


	 public static void main(String[] args) {
	        long startTime = System.currentTimeMillis();
	        
	        for (int k = 200; k <= 1000000; k *= 2) {
	            n = k; // N�mero de nodos en el grafo
	            v = new String[n];
	            
	            for (int i = 0; i < n; i++) {
	                v[i] = "NODO" + i;
	            }

	            pesos = new int[n][n];
	            costes = new int[n][n];
	            escalas = new int[n][n];

	            rellenaPesosAleatorios(pesos); // Generar pesos aleatorios para las aristas
	            floyd(pesos, costes, escalas);

	            for (int origen = 0; origen < n; origen++) {
	                for (int destino = 0; destino < n; destino++) {
	                    if (origen != destino) {
	                        caminoMinimo(v, pesos, costes, escalas, origen, destino);
	                    }
	                }
	            }

	            long endTime = System.currentTimeMillis();
	            long duration = endTime - startTime;
	            System.out.println("n: " + n + " Tiempo: " + duration + " ms");
	        }
	    }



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
	// genera una matriz de pesos de aristas con valores aleatorios según enunciado */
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


//	static void escribeMatriz(int[][] a)
//	// imprime la matriz de costes 
//	{
//		int n = a.length;
//		for (int i = 0; i < n; i++) 
//		{
//			for (int j = 0; j < n; j++)
//				if (a[i][j]==10000000)
//	                            //System.out.println("NO  // ");
//				else
//				    //System.out.println(a[i][j] + "  // ");
//			//System.out.printlnln();
//		}
//		//System.out.printlnln();
//	}


	static void floyd(int[][] pesos, int[][] costes, int[][] escalas)
	// calculo a partir de la matriz de pesos de las matrices de costes minimos y la de escalas 
	{
		int n = pesos.length;

		// inicializar la matriz de costes mínimos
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
			//System.out.println("NO HAY CAMINO\n");
		}else {
			//System.out.println(v[origen] + "-->");
			trayectoria(v,escalas,origen,destino);
			//System.out.println(v[destino]+"\n");
		}
	}




	static void trayectoria(String[]v,int[][] escalas,int i, int j)
	// ayuda al metodo anterior a calcular recursivamente la trayectoria del camino minimo
	{
		// RELLENAR
		if(escalas[i][j]!=-1) {
			int pivote=escalas[i][j];
			trayectoria(v,escalas,i,pivote);
			//System.out.println(v[pivote] + "-->");
			trayectoria(v,escalas,pivote,j);
		}
		
	}

	}
