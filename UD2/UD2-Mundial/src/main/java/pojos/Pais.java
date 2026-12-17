package pojos;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Set;

public class Pais {
	private String code;
	private String nombre;
	
	public String getCode() {
		return code;
	}
	
	public void setCode(String code) {
		this.code = code;
	}
	
	public String getNombre() {
		return nombre;
	}
	
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public Set<Pais> getPaisesFrontera() {
		try (Connection con = DriverManager.getConnection("jdb:mysql://localhost/mundial", "root", "");
			PreparedStatement pstmt = con.prepareStatement("""
					SELECT c.code, c.name
					FROM Country c join Borders b on c.code = b.country1
					WHERE b.country2 = ?
							
					UNION
					
					SELECT c.code, c.name
					FROM Country c join Borders b on c.code = b.country2
					WHERE b.country1 = ?
					"""")) {
	}

}
