package pojos;

public class Partida {
	
	private int idPartida;
    private int ronda; 
    private String dniBlancas;
    private String dniNegras;
    private byte resultado; // 1 - ganan blancas, 2 - ganan negras, 0 - tablas.

	public int getIdPartida() {
		return idPartida;
	}

	public void setIdPartida(int idPartida) {
		this.idPartida = idPartida;
	}

	public int getRonda() {
		return ronda;
	}

	public void setRonda(int ronda) {
		this.ronda = ronda;
	}

	public String getDniBlancas() {
		return dniBlancas;
	}

	public void setDniBlancas(String dniBlancas) {
		this.dniBlancas = dniBlancas;
	}

	public String getDniNegras() {
		return dniNegras;
	}

	public void setDniNegras(String dniNegras) {
		this.dniNegras = dniNegras;
	}

	public byte getResultado() {
		return resultado;
	}

	public void setResultado(byte resultado) {
		this.resultado = resultado;
	}

	@Override
	public String toString() {
		return "Partida [idPartida=" + idPartida + ", ronda=" + ronda + ", dniBlancas=" + dniBlancas + ", dniNegras="
				+ dniNegras + ", resultado=" + resultado + "]";
	}
    
}
