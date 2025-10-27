package s4;

/* 
GRAFO COMPLETO(1) DE n NODOS

PESOS DE ARISTAS POSITIVOS Y NEGATIVOS

CALCULO DE TODOS LOS CAMINOS SIMPLES(2) DE CUALQUIER LONGITUD DESDE UN NODO origen a uno NODO destino  (origen!=destino)
Por ejemplo, (origen=0 ; destino=n-1)

(1) un grafo se dice completo si existe arista entre cualquier par de nodos

(2) un camino se dice simple si en su recorrido no repite ningun nodo
*/
 
import java.util.Random;

public class CaminosTodos 
{
static int n;
static String[] v; // vector de n nodos
static int[][] w; // matriz de pesos de aristas
static int origen;
static int destino;
static boolean[] marca;// para no repetir nodos (caminos simples)
static int[] camino; // trayectoria de camino que va calculando
static int coste; // coste acumulado del camino que va calculando
static int longitud; // nivel o longitud (numero de aristas) del camino que va calculando
static int cont; // cuenta los caminos encontrados que cumplen lo buscado


public static void main(String arg[]) 
{
n= Integer.parseInt(arg[0]); // numero nodos

v= new String[n];
valorNodos(v);

origen= 0;        // ejemplo enunciado
destino=n-1;      // ejemplo enunciado

w = new int[n][n];
pesosAleatoriosAristas(w);

marca = new boolean[n];
for (int j = 0; j < n; j++)
	marca[j] = false;
marca[origen] = true;

camino = new int[n];

camino[0] = origen;
longitud = 0;
cont=0;
coste = 0;
	
backtracking(origen);

if (cont==0)
	System.out.println("\nNO HAY NINGUN CAMINO");
else
        System.out.println("\nSE HAN ENCONTRADO "+cont+ " CAMINOS"); 
} // fin  main


static void valorNodos(String[]v)
// un ejemplo de valores genéricos a los nodos
{
	for (int i = 0; i < n; i++)
		v[i] = "NODO" + i;

	System.out.println("LOS NODOS SE LLAMAN ASI:");
	for (int i = 0; i < n; i++)
		System.out.println(v[i]);

}

static void pesosAleatoriosAristas(int[][]w)
// un ejempo de valores aleatorios a los pesos de las aristas
{
	Random r = new Random();
	for (int i = 0; i < n; i++)
		for (int j = 0; j < n; j++) 
                  { 
                  int opc= r.nextInt(2);
                  if (opc==1)
   		      w[i][j]= 10+ r.nextInt(90);
	          else
                      w[i][j]= -99+ r.nextInt(90);
                  }
	
	System.out.println("LA MATRIZ DE PESOS ES:");
	for (int i = 0; i < n; i++) 
		{
		for (int j = 0; j < n; j++)
			System.out.print(w[i][j] + "*");
		System.out.println();
		}
}

static void backtracking(int actual) 
{
	if (actual == destino) // solucion
	    {
		cont=cont+1;
		System.out.println();
	 	for (int l = 0; l <= longitud; l++)
			System.out.print(v[camino[l]] + "**");
                System.out.println();
		System.out.println("COSTE =" + coste);
	     }
	else
		for (int j = 0; j < n; j++)
			if (!marca[j] )   
                             // && w[actual][j]!=10000000, si pudiese no haber arista por no ser el grafo comoleto
			{
				longitud++;
				coste = coste + w[actual][j];
				marca[j] = true;
				camino[longitud] = j;
				backtracking(j);
				longitud--;
				coste = coste - w[actual][j];
				marca[j] = false;
			}
} // de backtracking

} // de clase
