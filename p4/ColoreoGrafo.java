package algstudent.s4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class ColoreoGrafo {
	
	static String[] colores = {"red", "blue", "green", 
			"yellow", "orange", "purple", "cyan", "magenta", "lime"};

	public static Map<String, String> realizarVoraz(Map<String, List<String>> grafo){
		Estado estadoActual=new Estado(grafo.size());
		List<String> nodos = new ArrayList<>(grafo.keySet());
		nodos.sort(Comparator.comparingInt(nodo -> -grafo.get(nodo).size())); // Ordena por grado (mayor primero)
		//"Modifica el algoritmo para que ordene los nodos alfabéticamente en lugar de por grado."
		//nodos.sort(String::compareTo);
		int i=0;
		while(!nodos.isEmpty() && !estadoActual.esSolucion()) {
			String nodo=nodos.get(i);
			
			List<String> vecinos = new ArrayList<>();
			for (Object obj : grafo.get(nodo)) {
	              vecinos.add(String.valueOf(obj)); //Convierto a String
	        }
			
			String color=seleccionarCandidato(nodo,estadoActual,vecinos);
			if(color!=null) {
				estadoActual.add(nodo, color);
			}
			i++;
		}
		//Mostrar cuantos colores se han usado
		Set<String> coloresUsados = new HashSet<>(estadoActual.getResultado().values());
		System.out.println("Número de colores usados: " + coloresUsados.size());
		return estadoActual.getResultado();
	}
    
	private static String seleccionarCandidato(String nodo, Estado estadoActual, List<String> vecinos) {
		Set<String> coloresUsados = new HashSet<>(); //Utilizo un HashSet asi la complejidad de acceder al color es O(1)

        for (String vecino : vecinos) { //Recorro cada vecino en la lista de vecinos
        	if (estadoActual.esFactible(nodo, nodo, vecinos)) { //Miro si es factible
        		String colorVecino = estadoActual.getResultado().get(vecino); //Obtengo el color del vecino (No puede ser el mismo)
        		coloresUsados.add(colorVecino); //Añado ese color a colores usados
        	}
        }
        //Asigno el primer color disponible
        for (String color : colores) {
            if (!coloresUsados.contains(color)) {
                return color;
            }
        }
        //"Haz que el algoritmo funcione incluso si se necesitan más colores que los definidos inicialmente."
//        for (int i = 0; ; i++) {
//            String color = (i < colores.length) ? colores[i] : "color" + i;
//            if (!coloresUsados.contains(color)) {
//                return color;
//            }
//        }
		return null;
	}
	public static Map<String, String> realizarWelshPowell(Map<String, List<String>> grafoOriginal) {
	    // Convertimos todas las claves y valores del grafo a Strings por si vienen como Long desde el JSON
	    Map<String, List<String>> grafo = new HashMap<>();
	    for (Map.Entry<String, List<String>> entry : grafoOriginal.entrySet()) {
	        String nodo = String.valueOf(entry.getKey()); // Convertimos la clave a String
	        List<String> vecinos = new ArrayList<>();
	        for (Object vecino : entry.getValue()) {
	            vecinos.add(String.valueOf(vecino)); // Convertimos cada vecino a String
	        }
	        grafo.put(nodo, vecinos); // Agregamos la entrada convertida al nuevo grafo
	    }

	    // Este mapa guardará la solución final: qué color se asignó a cada nodo
	    Map<String, String> resultado = new HashMap<>();

	    // Creamos una lista de nodos y los ordenamos por grado (número de vecinos) de mayor a menor
	    List<String> nodos = new ArrayList<>(grafo.keySet());
	    nodos.sort((a, b) -> Integer.compare(grafo.get(b).size(), grafo.get(a).size()));

	    int colorIndex = 0; // Índice del color actual dentro del array de colores

	    // Mientras no hayamos coloreado todos los nodos
	    while (resultado.size() < grafo.size()) {
	        // Obtenemos el color actual (si se acaban los definidos, generamos nuevos como "color9", "color10", etc.)
	        String colorActual = (colorIndex < colores.length) ? colores[colorIndex] : "color" + colorIndex;

	        // Recorremos los nodos en orden
	        for (String nodo : nodos) {
	            // Si el nodo ya fue coloreado, lo ignoramos
	            if (resultado.containsKey(nodo)) continue;

	            boolean puedeColorearse = true;

	            // Verificamos que ninguno de sus vecinos ya tenga este color
	            for (String vecino : grafo.get(nodo)) {
	                if (colorActual.equals(resultado.get(vecino))) {
	                    puedeColorearse = false;
	                    break; // Si un vecino ya tiene ese color, no podemos usarlo
	                }
	            }

	            // Si es seguro usar el color, lo asignamos al nodo
	            if (puedeColorearse) {
	                resultado.put(nodo, colorActual);
	            }
	        }

	        // Pasamos al siguiente color
	        colorIndex++;
	    }

	    // Retornamos el mapa con el coloreo final
	    return resultado;
	}
	
	//ESTRATEGIA ALEATORIA
	public static Map<String, String> realizarAleatorio(Map<String, List<String>> grafoOriginal) {
	    // Creamos un nuevo grafo asegurándonos de convertir todas las claves y vecinos a String
	    // Esto es necesario porque el JSON puede contener tipos como Long que dan error
	    Map<String, List<String>> grafo = new HashMap<>();
	    for (Map.Entry<String, List<String>> entry : grafoOriginal.entrySet()) {
	        String nodo = String.valueOf(entry.getKey()); // Convertimos clave a String
	        List<String> vecinos = new ArrayList<>();
	        for (Object vecino : entry.getValue()) {
	            vecinos.add(String.valueOf(vecino)); // Convertimos cada vecino a String
	        }
	        grafo.put(nodo, vecinos); // Insertamos la entrada en el nuevo grafo
	    }

	    // Obtenemos la lista de nodos y la desordenamos aleatoriamente
	    List<String> nodos = new ArrayList<>(grafo.keySet());
	    Collections.shuffle(nodos); // Hace que el orden de coloreo sea aleatorio

	    // Este mapa almacenará la solución final: qué color se asignó a cada nodo
	    Map<String, String> resultado = new HashMap<>();

	    // Recorremos los nodos en el orden aleatorio
	    for (String nodo : nodos) {
	        // Conjunto para almacenar los colores ya usados por los vecinos de este nodo
	        Set<String> coloresUsados = new HashSet<>();
	        for (String vecino : grafo.get(nodo)) {
	            if (resultado.containsKey(vecino)) {
	                coloresUsados.add(resultado.get(vecino)); // Agregamos el color del vecino si ya está coloreado
	            }
	        }

	        // Buscamos el primer color disponible que no esté en los vecinos
	        for (String color : colores) {
	            if (!coloresUsados.contains(color)) {
	                resultado.put(nodo, color); // Asignamos ese color al nodo
	                break; // Pasamos al siguiente nodo
	            }
	        }
	    }

	    // Devolvemos el resultado final del coloreo aleatorio
	    return resultado;
	}


}




