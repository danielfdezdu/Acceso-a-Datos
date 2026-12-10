package app;

import java.io.IOException;
import java.util.Map;
import java.util.List;
import javax.xml.parsers.ParserConfigurationException;

import org.xml.sax.SAXException;

import pojos.*;

public class Main {

	// Ejercicio 6. Completar el método para que pueda imprimir cualquier tipo de lista.
	private static void mostrar(...) {
		// Completar
    }
	
	public static void main(String[] args) {

		Competicion competicion = new Competicion("Torneo Ajedrez curso 26-27");
		
		// Ejercicio 1.
		// Lectura del fichero jugadores.txt y volcado de la información a la clase Competición
		try {
			competicion.leerJugadores("datos/jugadores.txt");
			competicion.getJugadores().forEach(System.out::println);
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
		
		// Ejercicio 2
		// Lectura del fichero partidas.xml
		try {
			competicion.leerResultados("datos/partidas.xml");
			mostrar(competicion.getPartidas());
		} catch (ParserConfigurationException | SAXException | IOException e) {
			System.out.println(e.getMessage());
		}
		
		// Ejercicio 3
		// Calcular los puntos de cada jugador y ordenarlos en base a ellos.
		competicion.ordenarJugadoresPorPuntos();
		mostrar(competicion.getJugadores());
	    
	    
	    // Ejercicio 4
	    // Almacenar en un fichero de texto los jugadores ordenados por puntos 
	    try {
	        competicion.guardarClasificacion("datos/clasificacion.txt");
	        System.out.println("Clasificación guardada correctamente.");
	    } catch (IOException e) {
	        System.out.println("Error al guardar la clasificación.");
	    }
	    
	    // Ejercicio 5
	    // Leer fichero JSON y mostrar las pruebas que supervisa cada profesor
	    try {
            competicion.leerDetalles("datos/detalles_partidas.json");
            mostrar(competicion.getDetalles());
        } catch (IOException e) {
            System.out.println("Error al leer el fichero JSON: " + e.getMessage());
        }
	}
}
