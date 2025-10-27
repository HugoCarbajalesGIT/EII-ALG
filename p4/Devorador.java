package algstudent.s4;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.*;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class Devorador {
	public static void main(String[] args) {
		JSONParser parser = new JSONParser();
		try (FileReader reader = new FileReader(args[0])) {
			JSONObject jsonObject = (JSONObject) parser.parse(reader);
			@SuppressWarnings("unchecked")
			Map<String, List<String>> grafo = (Map<String, List<String>>) jsonObject.get("grafo");

			Map<String, String> solucion = ColoreoGrafo.realizarVoraz(grafo);
			verificarColoreo(grafo,solucion);
			//"Añade una función que verifique que ningún par de nodos adyacentes tienen el mismo color."
			
			
			try (FileWriter file = new FileWriter("solucion.json")) {
				file.write(new JSONObject(solucion).toJSONString());
			}

			if (solucion != null) {
				System.out.println("Solucion encontrada: " + solucion);
			} else {
				System.out.println("No se encontrado solucion.");
			}
		} catch (IOException | ParseException e) {
			e.printStackTrace();
		}
	}
	public static boolean verificarColoreo(Map<String, List<String>> grafoOriginal, Map<String, String> solucion) {
	    // Convertimos claves y valores a String por seguridad
	    Map<String, List<String>> grafo = new HashMap<>();
	    for (Map.Entry<String, List<String>> entry : grafoOriginal.entrySet()) {
	        String nodo = String.valueOf(entry.getKey());
	        List<String> vecinos = new ArrayList<>();
	        for (Object vecino : entry.getValue()) {
	            vecinos.add(String.valueOf(vecino));
	        }
	        grafo.put(nodo, vecinos);
	    }

	    // Verificamos si dos nodos adyacentes tienen el mismo color
	    for (String nodo : grafo.keySet()) {
	        String colorNodo = solucion.get(nodo);
	        for (String vecino : grafo.get(nodo)) {
	            if (colorNodo != null && colorNodo.equals(solucion.get(vecino))) {
	                System.out.println("Conflicto entre " + nodo + " y " + vecino);
	                return false;
	            }
	        }
	    }
	    System.out.println("No hay conflictos");
	    return true;
	}


}
