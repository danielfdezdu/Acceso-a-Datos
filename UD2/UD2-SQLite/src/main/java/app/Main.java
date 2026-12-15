package app;

import lib.Trenes;
import pojos.Ruta;

public class Main {

	public static void main(String[] args) {
		if (!Trenes.existeBD()) {
			Trenes.crearBD();
			Trenes.cargaInicial(); // Ficticio. Para la práctica.
		}
		
		Ruta.addRuta("Lugo", "Madrid", 500);
		Ruta.addRuta("Madrid", "Lugo", 500);
		
		Ruta
			.getRutas("Lugo", "Madrid")
			.forEach(System.out::println);
	}

}
