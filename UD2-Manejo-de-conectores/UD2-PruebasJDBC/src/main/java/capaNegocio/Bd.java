package capaNegocio;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class Bd {
	public static Connection getConnection(String usuario, String password) {
		try {
			return DriverManager.getConnection("jdbc:mysql://localhost:3306/Northwind", usuario, password);
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		return null;
	}
	
	// Ejercicio 13
	
	public static List<String> getTablasYVistas() {
		List<String> res = new ArrayList<String>();
		
		try (Connection con = Bd.getConnection("root", "")) {
			DatabaseMetaData dbmd = con.getMetaData();
			String[] filtro = {"TABLE", "VIEW"};
			
			ResultSet rs = dbmd.getTables(con.getCatalog(), con.getSchema(), "%", filtro);		
			
			while (rs.next()) {
				String nombre = rs.getString("TABLE_NAME");
				String tipo = rs.getString("TABLE_TYPE");
				
				res.add(nombre + " " + tipo);
			}
			
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
		return res.isEmpty()? null : res;
	}
	
	// Ejercicio 14
	
	public static List<String> getProcedimientos() {
		List<String> res = new ArrayList<String>();
	
		try (Connection con = Bd.getConnection("root", "")) {
			DatabaseMetaData dbmd = con.getMetaData();
		
			ResultSet rs = dbmd.getProcedures(con.getCatalog(), con.getSchema(), "%");		
		
			while (rs.next()) {
				String nombre = rs.getString("PROCEDURE_NAME");
				String tipo = "";
				if (rs.getShort("PROCEDURE_TYPE") == 1)
						tipo = "Procedimiento almacenado";
				else if (rs.getShort("PROCEDURE_TYPE") == 2)
					tipo = "Function";
				res.add(nombre + tipo);
			}
		
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	
		return res.isEmpty()? null : res;
    } 
	
	// Ejercicio 15
	
	public static List<String> getInfoTablas(String tabla) {
		List<String> res = new ArrayList<String>();

		try (Connection con = Bd.getConnection("root", "")) {
			DatabaseMetaData dbmd = con.getMetaData();
	
			ResultSet rs = dbmd.getColumns(con.getCatalog(), null, tabla, null);		
	
			while (rs.next()) {
				String nombre = "Columna = " + rs.getString("TABLE_NAME") + "\n";
				String tipo = "Tipo = " + rs.getString("TYPE_NAME") + "\n";
				String tamanio = "Tamaño = " + rs.getString("COLUMN_SIZE") + "\n";
				String separador = "----------------------------------\n";
				res.add(nombre + tipo + tamanio + separador);
			}
	
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}

		return res.isEmpty()? null : res;
	}
	
	// Ejercicio 16
	
	public static List<String> getPK(String tabla) {
		List<String> res = new ArrayList<String>();

		try (Connection con = Bd.getConnection("root", "")) {
			DatabaseMetaData dbmd = con.getMetaData();
	
			ResultSet rs = dbmd.getPrimaryKeys(con.getCatalog(), null, tabla);		
	
			while (rs.next()) {
				String nombre = "Columna = " + rs.getString("TABLE_NAME");
				res.add(nombre);
			}
	
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}

		return res.isEmpty()? null : res;
	}
	
	// Ejercicio 17
	
	
	
	// Ejercicio 18
	
	public static List<String> getInfoConsulta(String consulta) {
		List<String> res = new ArrayList<String>();

		try (Connection con = Bd.getConnection("root", "");
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(consulta)) {
			
			ResultSetMetaData rsmd = rs.getMetaData();
	
			res.add("Número columnas: " + rsmd.getColumnCount() + "\n");
			
			for(int i = 1; i <= rsmd.getColumnCount(); i++) {
				res.add("Columna " + rsmd.getColumnName(i));
				res.add("Tipo " + rsmd.getColumnTypeName(i));
				res.add("Tamaño " + rsmd.getColumnDisplaySize(i));
				res.add("------------------------------------");
			}

		} catch (SQLException e) {
			System.out.println(e.getMessage());
		}
		
		return res.isEmpty()? null : res;
	}
	
}
