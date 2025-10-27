package s6_2.RyP;

import java.util.ArrayList;

/**
 * Clase principal generica que implementa la tecnica de Ramificacion y Poda
 */
public class RamificaYPoda 
{
	public static final boolean TRAZA = false;	// Activa o Desactiva traza por pantalla
	
	protected ColaPrioridad cola;	// nodos pendientes de expandir 
	protected Estado nodoRaiz;		// contiene el nodo inicial
 
	protected Estado mejorSolucion;	// almacena la primera solución encontrada

	/**
	 * Constructor
	 */
	public RamificaYPoda(boolean comprobarRepetido) 
	{
		cola = new ColaPrioridad(comprobarRepetido); //Crea la cola vacía
	}

	/**
	 * Método principal que implementa la ejecución de la técnica Ramifica y Poda
	 * pero deteniéndose al encontrar la primera solución.
	 */
	public void ramificaYPoda(Estado nodoRaiz) 
	{ 
		this.nodoRaiz = nodoRaiz;
		cola.insertar(nodoRaiz); 

		// Procesamos los estados de la cola
		while (!cola.vacia())	
		{
			Estado actual = cola.sacarMejorNodo();	// recuperamos el estado más prometedor
			
			if (TRAZA){
				System.out.println("--> Sacar mejor nodo de la cola de prioridad");
				System.out.println(actual);				
			}

			ArrayList<Estado> hijos = actual.expandir(); 	// expandimos todos los hijos válidos

			for (Estado estadoHijo : hijos)
			{
				if (estadoHijo.solucion())	// ¿Es una solución?
				{
					mejorSolucion = estadoHijo;

					if (TRAZA) {
						System.out.println("*** Primera solución encontrada");
					}

					return; // TERMINA en cuanto encuentra la primera solución
				}
				else
				{
					cola.insertar(estadoHijo);
				}
			}
		}
	}

	public Estado getNodoRaiz() 
	{
		return nodoRaiz;
	}

	public Estado getPrimeraSolucion() {
		return mejorSolucion;
	}

	public void mostrarTrazaSolucion() 
	{
		System.out.println("**************************************************************");
		System.out.println("Camino para alcanzar la primera solución encontrada:");
		if (mejorSolucion == null) 
		{
			System.out.println("Original:");
			System.out.println(nodoRaiz);
			System.out.println("NO HAY SOLUCIÓN");
		} 
		else
		{
			ArrayList<Estado> resultado = cola.rutaHastaRaiz(mejorSolucion);

			for (int i = 1; i <= resultado.size(); i++)
			{
				if (i == 1)
				{
					System.out.println("Estado inicial (nodo raíz):");
					System.out.println(resultado.get(resultado.size() - i));
				}
				else
				{
					System.out.println("Nivel " + (i - 1) + ":");
					System.out.println(resultado.get(resultado.size() - i));
				}
			}
			System.out.println("\nSolución encontrada en " + mejorSolucion.getProfundidad() + " pasos");	
		}
	}
}
