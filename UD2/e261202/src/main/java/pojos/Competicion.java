package pojos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;

import org.xml.sax.SAXException;

import handlers.Handler;
import tools.jackson.databind.ObjectMapper;
import pojos.Partida;

public class Competicion {

	private String nombre;
    private ArrayList<Jugador> jugadores;
    private ArrayList<Partida> partidas;
    private ArrayList<DetallePartida> detalles;
    
    /*--------------------------------------------------
     * 					Constructor
     *--------------------------------------------------*/
    public Competicion(String nombre) {
    	this.nombre = nombre;
        jugadores = new ArrayList<Jugador>();
        partidas = new ArrayList<Partida>();
        detalles = new ArrayList<DetallePartida>();
    }

    /*--------------------------------------------------
     * 					Getters y Setters
     *--------------------------------------------------*/
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public ArrayList<Jugador> getJugadores() {
		return jugadores;
	}

	public void setJugadores(ArrayList<Jugador> jugadores) {
		this.jugadores = jugadores;
	}

	public ArrayList<Partida> getPartidas() {
		return partidas;
	}

	public void setPartidas(ArrayList<Partida> partidas) {
		this.partidas = partidas;
	}

	public ArrayList<DetallePartida> getDetalles() {
		return detalles;
	}

	public void setDetalles(ArrayList<DetallePartida> detalles) {
		this.detalles = detalles;
	}
    
	/*--------------------------------------------------
     * 					Ejercicios
     *--------------------------------------------------*/
    
	// Ejercicio 1. Lectura de jugadores y registro en una lista.
	public void leerJugadores(String nombreFichero) throws IOException {
		
		Jugador nuevoJugador = null;
		try (BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\ferdurdan\\Desktop\\e261202\\datos\\jugadores.txt"))) {
			String linea;
			br.readLine();
			while ((linea = br.readLine()) != null) {
				jugadores.add(nuevoJugador);
			}
			
		} catch (FileNotFoundException ex) {
			System.out.println("No se encontró el fichero.");
		} catch (IOException ex) {
			System.out.println(ex.getMessage());
		}

    }
	
	// Ejercicio 2. Lectura de resultados desde el fichero XML
	public void leerResultados(String nombreFichero)
	        throws ParserConfigurationException, SAXException, IOException {
		
		try {
			SAXParserFactory factory = SAXParserFactory.newInstance();
			SAXParser parser = factory.newSAXParser();
			Handler handler = new Handler();
			parser.parse("datos/partidas.xml", handler);
			
			List<Partida> partidas = handler.get();
			if(partidas != null)
			partidas.forEach(System.out::println);
			
			else
				System.out.println("No hay ninguna partida.");
		} catch (SAXException ex) {
			System.out.println(ex.getMessage());
		} catch (IOException ex) {
			System.out.println(ex.getMessage());
		}

	}

	// Ejercicio 3. Cálculo de puntos por jugador y ordenación de resultados.
	public void ordenarJugadoresPorPuntos() {
		

		for(Jugador jugador : jugadores) {
			jugador.compareTo(jugador);
			if (jugador.getClasificacion() > jugador.getClasificacion()) {
				System.out.print(jugador);
			}
			
		}
	    
	}
	
	// Ejercicio 4. Exportación de resultados a un fichero de texto.
	public void guardarClasificacion(String nombreFichero) throws IOException {
		
		Scanner in = new Scanner(System.in);
		String puesto = "";
		String dni = "0";
		String nombre = "";
		String apellidos = "";
		double puntos = 0.0;
		int victorias = 0;
		int derrotas = 0;
		int tablas = 0;
		
		try (BufferedWriter bw= new BufferedWriter(new FileWriter("Clasificación.txt", true))) {
			while((puesto = in.nextLine()).length() != 0){
				bw.write(puesto + ";"
						+ dni + ";"
						+ nombre + ";"
						+ apellidos + ";"
						+ puntos + ";"
						+ victorias + ";"
						+ derrotas + ";"
						+ tablas);
				bw.newLine();
			}
			
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}		
		
	}
	
	// Ejercicio 5.a Lectura de fichero de detalles desde un JSON.
	public void leerDetalles(String nombreFichero) throws IOException {
	    
		ObjectMapper objectMapper = new ObjectMapper();
		detalles = objectMapper.readValue(new File("datos/detalles_partidas.json"), DetallePartida.class);
		
	}
	
	// Ejercicio 5.b Localización de las aperturas utilizadas por un jugador
	public List<String> getAperturas(String dni){
		
	}
}