package algstudent.s4;

import java.io.*;
import java.util.*;
import org.json.simple.*;
import org.json.simple.parser.*;

public class DevoradorTiempo{
    public static void main(String[] args) {
        
        for (int n = 8; n <= 1000000; n *= 2) {
            Map<String, List<String>> grafo = cargarGrafo("g" + n + ".json");
            
            if (grafo == null) {
                System.out.println("No se pudo leer el archivo para N = " + n);
                continue;
            }
            
            long startTime = System.currentTimeMillis();
            
            for(int i=0; i<Integer.parseInt(args[0]);i++) {
                ColoreoGrafo.realizarVoraz(grafo);
            }
            
            long endTime = System.currentTimeMillis();
            long duration = endTime - startTime;
            
            System.out.println("n: " + n + " Tiempo: " + duration + " ms");
        }
    }

    private static Map<String, List<String>> cargarGrafo(String archivo) {
        JSONParser parser = new JSONParser();
        try (FileReader reader = new FileReader(archivo)) {
            JSONObject jsonObject = (JSONObject) parser.parse(reader);
            @SuppressWarnings("unchecked")
            Map<String, List<String>> grafo = (Map<String, List<String>>) jsonObject.get("grafo");
            return grafo;
        } catch (IOException | ParseException e) {
            e.printStackTrace();
            return null;
        }
    }
}
