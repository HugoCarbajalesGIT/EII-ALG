package algstudent.s4;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Estado {
	private Map<String,String> resultado;
	private int tamano;

	public Estado(int tamano) {
		this.resultado=new HashMap<>();
		this.tamano=tamano;
	}
	
	public boolean esSolucion() {
		return tamano==resultado.size();
		
	}
	public void add(String nodo, String color) {
		resultado.put(nodo, color);
	}
	
	public boolean esFactible(String nodo,String color,List<String> vecinos) {
        for (String cercano : vecinos) {
              String colorVecino = resultado.get(cercano);
              if (colorVecino != null && colorVecino.equals(color)) {
                  return false;
               }
           }
            return true;
	}
	public Map<String,String>getResultado(){
		return this.resultado;
	}
}
