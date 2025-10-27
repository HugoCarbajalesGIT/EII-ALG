// CLASE PARA INSTANCIAR OBJETOS DE TIPO ESTADO
// DEL ARBOL DE DESARROLLO DE ESTADOS DEL PROBLEMA.
// HABRA QUE CONCRETAR ESTA CLASE PARA CADA PROBLEMA 
// (Implementando los metodos abstractos)

package s6_2.RyP;

import java.util.ArrayList;
import java.util.UUID;

public abstract class Estado implements Comparable<Estado> 
{
	protected int valorHeuristico; 	// valor del heuristico calculado

	protected int profundidad;		// numero de nodos desarrollados en una rama
	protected UUID id;			// ID de este estado
	protected UUID idPadre;			// ID del nodo padre para poder realizar trazabilidad

	public Estado() 
	{ //valores por defecto
		profundidad = 0; 
		idPadre = null; //no tiene nodo padre el nodo raiz 
		id= UUID.randomUUID();
	}

	/**
	 * Devuelve valor del heuristico correspondiente al estado
	 * Se utiliza internamente para comparar estados y ordenarlos en la cola de prioridad 
	 * @return Valor del heuristico de ramificacion para el estado
	 */
	public int getHeuristico() 
	{
		return valorHeuristico; 
	}

	/**
	 * Calcula el valor del heuristico y lo guarda
	 */
	public abstract void calcularValorHeuristico();

	/**
	 * Genera todos los hijos validos del actual
	 * @return ArrayList con todos los hijos
	 */
	public abstract ArrayList<Estado> expandir();

	/**
	 * Comprueba si el estado actual es solucion
	 * @return true- si es solucion
	 */
	public abstract boolean solucion();
	
	/**
	 * Profundidad del arbol a la que se encuentra el estado,
	 * esto se corresponde con el numero de elemento completado 
	 * en la tupla de la solucion parcial
	 * @return Profundidad del arbol
	 */
	public int getProfundidad() 
	{
		return profundidad;
	}

	public UUID getIdPadre() 
	{
		return idPadre;
	}
	
	public UUID getId()
	{
		return id;
	}

	public boolean equals(Estado n) 
	{
		return (n.toString().equals(toString()));
	}

	/**
	 * Para implementar la interfaz Comparable que utiliza
	 * el monticulo de Ramificacion y Poda
	 */
	@Override
	public int compareTo(Estado nodo2) 
	{
		if (valorHeuristico>nodo2.valorHeuristico) 
			return 1; //this tiene mas prioridad
		else if (valorHeuristico == nodo2.valorHeuristico) 
			return 0; //los dos tienen la misma prioridad
		else return -1; //this tienen menos prioridad
	}

	/**
	 * Si no se sobreescribe este metodo no hay cota inicial
	 * @return Valor MAX_VALUE, no hay cota inicial
	 */
	public int valorInicialPoda() 
	{
		return Integer.MAX_VALUE; //por defecto
	}

}
