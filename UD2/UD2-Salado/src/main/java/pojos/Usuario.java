package pojos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Usuario {
	private String nombre;
	private String contraseña;
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public String getContraseña() {
		return contraseña;
	}
	
	public void setContraseña(String contraseña) {
		this.contraseña = contraseña;
	}
	
	public boolean add() {
		try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/seguridad", "root", "");
			 PreparedStatement pstmt = con.prepareStatement("""
			 	INSERT INTO usuarios
			 		(nombre, password)
			 	VALUES
			 	    (?, ?)
			 """)){
			
			pstmt.setString(1, this.nombre);
			pstmt.setString(2, Cifrado.getHashRobusto(this.contraseña));
			
			return pstmt.executeUpdate() == 1;
		
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			return false;
		}
	}
	
	public boolean validar() {
		try (Connection con = DriverManager.getConnection("jdbc:mysql://localhost/seguridad", "root", "");
			 PreparedStatement pstmt = con.prepareStatement("""
			 	SELECT password
			 	FROM usuarios
			 	WHERE nombre = ?
			""")){
			
			pstmt.setString(1, this.nombre);
			ResultSet rs = pstmt.executeQuery();
				
			if (rs.next()) {
				String sal = rs.getString(1).substring(0, 6);
				String hashRobusto = rs.getString(1).substring(6);
				
				String hash = Cifrado.getSHA1(this.contraseña);
				String hashRobustoFinal = Cifrado.getSHA1(sal + hash);
				
				return hashRobustoFinal.equals(hashRobusto);
				
			} else
				return false;
			
		} catch (SQLException e) {
			System.out.println(e.getMessage());
			return false;
		}
	}
	
}
