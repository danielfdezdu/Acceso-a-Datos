package pojos;

import java.util.Arrays;

public class DetallePartida {
	private int idPartida;
	private int duracion;
	private String[] apertura;
	private String nombre;
	private String variante;
	private String[] incidencias;
	private String arbitro;
	
	public int getIdPartida() {
		return idPartida;
	}
	public void setIdPartida(int idPartida) {
		this.idPartida = idPartida;
	}
	public int getDuracion() {
		return duracion;
	}
	public void setDuracion(int duracion) {
		this.duracion = duracion;
	}
	public String[] getApertura() {
		return apertura;
	}
	public void setApertura(String[] apertura) {
		this.apertura = apertura;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getVariante() {
		return variante;
	}
	public void setVariante(String variante) {
		this.variante = variante;
	}
	public String[] getIncidencias() {
		return incidencias;
	}
	public void setIncidencias(String[] incidencias) {
		this.incidencias = incidencias;
	}
	public String getArbitro() {
		return arbitro;
	}
	public void setArbitro(String arbitro) {
		this.arbitro = arbitro;
	}
	
	@Override
	public String toString() {
		return "DetallePartida [idPartida=" + idPartida + ", duracion=" + duracion + ", apertura="
				+ Arrays.toString(apertura) + ", nombre=" + nombre + ", variante=" + variante + ", incidencias="
				+ Arrays.toString(incidencias) + ", arbitro=" + arbitro + "]";
	}
	
}
