package pojos;

public class Jugador implements Comparable<Jugador> {
	private String id;
	private String nombre;
	private String[] apellidos;
	private String enseñanza;
	private double puntos;
	private int victorias;
	private int derrotas;
	private int tablas;
	private int clasificacion = 1;
	
	public int getClasificacion() {
		return clasificacion;
	}

	public void setPuntos(double puntos) {
		this.puntos = puntos;
	}

	public void setVictorias(int victorias) {
		this.victorias = victorias;
	}

	public void setDerrotas(int derrotas) {
		this.derrotas = derrotas;
	}

	public void setTablas(int tablas) {
		this.tablas = tablas;
	}

	public int getVictorias() {
		return victorias;
	}

	public int getDerrotas() {
		return derrotas;
	}

	public int getTablas() {
		return tablas;
	}

	public double getPuntos() {
		return puntos;
	}

	public String getId() {
		return id;
	}
	
	public void setId(String id) {
		this.id = id;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public String[] getApellidos() {
		return apellidos;
	}
	
	public void setApellidos(String[] apellidos) {
		this.apellidos = apellidos;
	}
	
	public String getEnseñanza() {
		return enseñanza;
	}
	
	public void setEnseñanza(String enseñanza) {
		this.enseñanza = enseñanza;
	}

	@Override
	public int compareTo(Jugador o) {
		puntos = victorias + tablas/2;
		
		if(this.puntos > o.puntos) {
			clasificacion = clasificacion;
		} else {
			clasificacion += 1;
		}
		return clasificacion;
	}

	
}
