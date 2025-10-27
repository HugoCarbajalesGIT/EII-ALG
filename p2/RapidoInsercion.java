package p2;

/* Este programa sirve para ordenar n elementos por Hoare */

public class RapidoInsercion
{
static int []v;

public static void rapidoInsercion (int[] v,int inf, int sup, int k) 
{
	rapirec(v,inf,sup,k);
}

private static void rapirec (int[] v, int inf, int sup, int k) 
{
	int m;
	if(sup-inf + 1<= k){
		 InsercionMod.insercionMod(v, inf, sup);
	}else
	{
		m=particion(v,inf,sup);
		rapirec(v,inf,m-1,k);
		rapirec(v,m+1,sup,k);
	}
}


/* Intercambia los elementos de las posiciones i, j en el array a
 es O(1)	 */
private static void intercambiar (int[] v, int i, int j)
{
	int t;
	t=v[i];v[i]=v[j];v[j]=t;
}	

/** Deja el pivote en una posicion tal que a su izquierda no 
    hay ningun mayor, ni a la derecha ningun menor.
    Es un proceso lineal O(n).  */

private static int particion(int[]v,int iz,int de) 
{
	int i, pivote;
	intercambiar (v, (iz+de)/2,iz);
	//el pivote es el de centro y se cambia con el primero
	pivote= v[iz]; 
	i= iz;
	for (int s= iz+1; s <= de; s++) 
		if (v[s] <= pivote) 
		{
			i++;
			intercambiar(v,i,s);
		}
	intercambiar(v,iz,i);//se restituye el pivote donde debe estar
	return i; // retorna la posicion en que queda el pivote 
}	  
} 

