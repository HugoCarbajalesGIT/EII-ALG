package p3;

public class Sustraccion3
{

static long cont;
//a=2,b=1;k=0,O(2^(n/1) complejidad exponencial
public static void rec3 (int n)
{
	if (n<=0) 
		cont++;
	else
	{
		cont++;   // O(1)    
		rec3 (n-1);
		rec3 (n-1);
	}
}

public static void main (String arg []) 
{
	long t1,t2,cont;
	int nVeces= Integer.parseInt (arg [0]);
	 
	for (int n=20;n<=100;n++) //Crece de 1 en 1 porq 2^n+1 = 2*2^n si 2^n tarda t entonces cuando n=20 el tiempo va 2t, se ajustan los milisegundos mejor q multiplicando por 2
	{
		t1 = System.currentTimeMillis ();

		for (int repeticiones=1; repeticiones<=nVeces;repeticiones++)
		{ 
			cont=0;
			rec3 (n);
		} 

		t2 = System.currentTimeMillis ();

		System.out.println (" n="+n+ "**TIEMPO="+(t2-t1)+"**nVeces="+nVeces);
	}  // for
} // main
} //class