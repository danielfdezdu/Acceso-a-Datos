package pojos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import lib.Trenes;

public class Ruta {
	private String origen;
	private String destino;
	private double distancia;
	
	public Ruta(String origen, String destino, double distancia) {
		this.origen = origen;
		this.destino = destino;
		this.distancia = distancia;
	}

	public String getOrigen() {
		return origen;
	}

	public void setOrigen(String origen) {
		this.origen = origen;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public double getDistancia() {
		return distancia;
	}

	public void setDistancia(double distancia) {
		this.distancia = distancia;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Ruta [origen=");
		builder.append(origen);
		builder.append(", destino=");
		builder.append(destino);
		builder.append(", distancia=");
		builder.append(distancia);
		builder.append("]");
		return builder.toString();
	}
	
	public static List<Ruta> getRutas(String c1, String c2){
		String sql = """
			Select ?, ?, r.distancia_km
			From RutaFerroviarias r
			Where r.idCiudadInicio = (
				Select IdCiudad
				From Ciudades
				Where nombre = ?
			) and r.idCiudadFin = (
				Select IdCiudad
				From Ciudades
				Where nombre = ?
			)
			
			Union
			
			Select ?, ?, r.distancia_km
			From RutaFerroviarias r
			Where r.idCiudadInicio = (
				Select IdCiudad
				From Ciudades
				Where nombre = ?
			) and r.idCiudadFin = (
				Select IdCiudad
				From Ciudades
				Where nombre = ?
			)
		""";
		
		ArrayList<Ruta> rutas = new ArrayList<Ruta>();
		try (Connection con = DriverManager.getConnection(Trenes.dbUrl);
			 PreparedStatement pstmt = con.prepareStatement(sql)) {
			
			pstmt.setString(1, c1);
			pstmt.setString(2, c2);
			pstmt.setString(3, c1);
			pstmt.setString(4, c2);

			pstmt.setString(5, c2);
			pstmt.setString(6, c1);
			pstmt.setString(7, c2);
			pstmt.setString(8, c1);
			
			ResultSet rs = pstmt.executeQuery();
			while (rs.next())
				rutas.add(new Ruta(
							rs.getString(1),
							rs.getString(2),
							rs.getDouble(3)
						));
			
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
		return rutas.isEmpty()? null : rutas;
	}
	
	
	public static void addRuta(String origen, String destino, double distancia) {
		int idOrigen = Ciudad.getId(origen);
		if (idOrigen == -1)
			idOrigen = Ciudad.add(origen, "España");
		
		int idDestino = Ciudad.getId(destino);
		if (idDestino == -1)
			idDestino = Ciudad.add(destino, "España");
		
		// Una mejora sería que los métodos de Ciudad utilizados no 
		// capturasen las excepciones, por lo que se propagarían hasta
		// aquí.
		// Dado que no se capturaron, se tienen que detectar los posibles
		// errores aquí.
		if (idOrigen == -1 || idDestino == -1) {
			System.out.println("Error al crear ciudad");
			return;
		}
		
		try (Connection con = DriverManager.getConnection(Trenes.dbUrl);
			 PreparedStatement pstmt = con.prepareStatement("""
			 	Insert into rutaFerroviarias
			 	(idCiudadInicio, idCiudadFin, distancia_km)
			 	values
			 	(?, ?, ?)
			 """)) {
					
				pstmt.setInt(1, idOrigen);
				pstmt.setInt(2, idDestino);
				pstmt.setDouble(3, distancia);
				
				pstmt.executeUpdate();	 
					
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}
}
