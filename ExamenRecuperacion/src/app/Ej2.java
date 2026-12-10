package app;

import java.util.HashMap;
import java.util.Scanner;

public class Ej2 {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		
		int cantidadVotaciones;	

		HashMap<String, Integer> ninotsAdultos = new HashMap<>();
		HashMap<String, Integer> ninotsNinos = new HashMap<>();
		
		while((cantidadVotaciones = in.nextInt()) != 0) {
			for(int i = 0; i < cantidadVotaciones; i++) {
				String nombre = in.next();
				int votos = 0;
				int votosMax = 0;
				if(nombre == nombre.toUpperCase()) {
					ninotsAdultos.put(nombre, votos++);
					
				} else if(nombre == nombre.toLowerCase()) {
					ninotsNinos.put(nombre, votos++);

				}
			}
			
			
			
			
			boolean empate = false;
			
			if (empate) {
				System.out.println("empate");
			} else {
				System.out.println(ninotsAdultos.keySet().toString());
				System.out.println(ninotsAdultos.values());
			}
			
			if (empate) {
				System.out.println("empate");
			} else {
				System.out.println(ninotsNinos.keySet().toString());
			}
			
		}
		
		
	}
	
}
