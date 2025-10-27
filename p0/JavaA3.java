package p0 ;
import java.util.ArrayList;
public class JavaA3
{

static boolean primoA3(int m)
{
for (int i=2;i<m/2;i++)
	if (m%i==0)
          return false;
 return true;
}
static ArrayList<Integer> listadoPrimos(int n){
	ArrayList<Integer>lSal=new ArrayList<>();
	for (int i=2;i<=n;i++){
		if(primoA3(i)){
			lSal.add(i);
		}
	}
	return lSal;
}

public static void main (String arg [] )
{
	long t1,t2;                  //obligatoriamente de tipo long para no desbordar
// la toma de tiempos en Java se verá con más profundidad en la sesión siguiente
	int n=10000;
	ArrayList<Integer>lPrimos;
	System.out.println("Tiempos del algoritmo A3");
	for(int i=0;i<8;i++){
		t1=System.currentTimeMillis();	// milisegundos (sin decimales) 
		lPrimos=listadoPrimos(n);
		t2=System.currentTimeMillis();	
		System.out.println ("tiempo para " + n + " = "+(t2-t1)+" milisegundos");
		n=n*2;
	}
} // fin de main

} // fin de clase