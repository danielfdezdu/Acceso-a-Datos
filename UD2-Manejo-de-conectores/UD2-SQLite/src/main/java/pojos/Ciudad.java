package pojos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import lib.Trenes;

public class Ciudad {
	public static int getId(String nombre) {
		try (Connection con = DriverManager.getConnection(Trenes.dbUrl);
			 PreparedStatement pstmt = con.prepareStatement("""
			 	Select idCiudad
			 	From Ciudades
			 	Where nombre = ?	
			 """)){
				 
			pstmt.setString(1, nombre);
			ResultSet rs = pstmt.executeQuery();
			if (rs.next())
				return rs.getInt(1);
			
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return -1; // Valor fuera del dominio que indica que la ciudad no existe.
	}
	
	public static int add(String ciudad, String pais) {
		try (Connection con = DriverManager.getConnection(Trenes.dbUrl);
				PreparedStatement pstmt = con.prepareStatement("""
			 	Insert into ciudades
					(nombre, pais)
				values
					(?, ?)
			 """)){
			
			pstmt.setString(1, ciudad);
			pstmt.setString(2, pais);
			pstmt.executeUpdate();

			return Ciudad.getId(ciudad);
			
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return -1; // Valor fuera del dominio que indica que la ciudad no existe.
	}
}