// ESTRUCTURA DE DATOS DE TIPO MONTICULO
// OFRECE UN COMPORTAMIENTO LOGARITMICO
// PARA METER NODOS Y SACAR EL MEJOR

package s6_2.RyP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.PriorityQueue;
import java.util.UUID;


public class ColaPrioridad 
{
	private boolean comprobarRepetido;

	// Cola de prioridad propiamente dicha, 
	// para almacenar estados pendientes de desarrollar
	private PriorityQueue<Estado> nodos;

	// Guarda estados ya desarrollados 
	// para componer la solucion y tambien
	// para saber que nodos han sido tratados	
	private HashMap<UUID,Estado> nodosUsados; 

	public ColaPrioridad(boolean comprobarRepetido) 
	{
		this.comprobarRepetido= comprobarRepetido;
		nodos = new PriorityQueue<Estado>();
		nodosUsados = new HashMap<UUID,Estado>();
	}

	public void insertar(Estado nodo) 
	{
		// Gestiona tema de estados repetidos:
		// Si no esta activada la comprobacion, inserta directamente en la cola
		// Si esta activada, comprueba si esta repetido --> entonces no lo inserta
		// De esta forma evitamos volver a comprobar estados ya comprobados, 
		// que podrian formar bucles infinitos
		if (!comprobarRepetido || !nodoRepetido(nodo)) 
		{
			nodos.add(nodo);
		}
	}

	/**
	 * Comprueba si un estado ya ha sido explorado
	 * @param nodo estado a comprobar
	 * @return true - si ya se ha explorado, false en caso contrario
	 */
	private boolean nodoRepetido(Estado nodo) 
	{
		// Recorre todos los estados ya explorados
		// creando una coleccion que se puede recorrer secuencialmente
		for (Estado n:nodosUsados.values())
		{
			if (nodo.equals(n))
				return true;
		}
		return false;
	}

	/**
	 * Comprueba si la cola de prioridad esta vacia
	 * @return true- si la cola esta vacia
	 */
	public boolean vacia() 
	{
		return nodos.isEmpty();
	}

	/**
	 * Accede a la cola de prioridad y consulta el estado mas prometedor; pero no lo extrae
	 * @return valor del heuristico del estado mas prometedor
	 */
	public int estimacionMejor() 
	{
		return nodos.peek().getHeuristico();
	}

	/**
	 * Devuelve estado mas prometedor de la cola de prioridad y lo elimina
	 * @return Devuelve estado mas prometedor
	 */
	public Estado sacarMejorNodo() 
	{
		Estado nodo=nodos.poll();
		nodosUsados.put(nodo.getId(),nodo);
		// lo guardamos porque puede ser parte de la 
		// solucion. Ademas, de este modo podemos 
		// saber si un nodo ya ha sido tratado
		return nodo;
	}

	/**
	 * Utiliza el campo id de los estados para recuperar el 
	 * camino desde el nodo proporcionados hasta el inicial
	 * @param nodo A partir del cual recuperamos el camino
	 * @return ArrayList con los estados que componen el camino
	 */
	public ArrayList<Estado> rutaHastaRaiz(Estado nodo) 
	/* calcula la ruta hasta el nodo raiz */
	{
		ArrayList<Estado> resultado= new ArrayList<Estado>();

		resultado.add(nodo); //annadimos el ultimo nodo tratado
		UUID idPadre = nodo.getIdPadre(); //buscamos su padre

		while (idPadre != null) 
			//mientras no llegue al nodo raiz
		{
			nodo = nodosUsados.get(idPadre);
			resultado.add(nodo);
			idPadre = nodo.getIdPadre();
		}

		return resultado;
	}
}
