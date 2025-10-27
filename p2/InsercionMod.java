package p2;

/* Este programa sirve para ordenar n elementos con un algoritmo cuadratico
excepto si el vector inicialmente esta ordenado o casi ordenado,
que es de complejidad lineal  (INSERCION ) */

public class InsercionMod
{
static int []v;


/* Ordenacion por el metodo de Insercion */
public static void insercionMod (int[] a, int inf, int sup) 
{
	int n= a.length;
	for (int i=inf+1;i<=sup;i++) 
	{
		int x=a[i];
		int j=i-1;
		while (j>=inf && x<a[j])
		{ 
			a[j+1]=a[j];
			j=j-1;
		}
		a[j+1]=x;
	}  // for
}
} 

