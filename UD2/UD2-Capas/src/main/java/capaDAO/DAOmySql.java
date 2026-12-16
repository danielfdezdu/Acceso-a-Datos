package capaDAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DAOmySql {
	private Connection con;
	private String bd;
	private String usuario;
	private String password;
	
	public Connection getCon() {
		return con;
	}
	
	public void setCon(Connection con) {
		this.con = con;
	}
	
	public String getBd() {
		return bd;
	}
	
	public void setBd(String bd) {
		this.bd = bd;
	}
	
	public String getUsuario() {
		return usuario;
	}
	
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	
	public String getPassword() {
		return password;
	}
	
	public void setPassword(String password) {
		this.password = password;
	}
	
	public DAOmySql(String bd, String usuario, String password) {
		this.bd = bd;
		this.usuario = usuario;
		this.password = password;
	}
	
	private void establecerConexion() throws SQLException {
		//lanzo el error para no ocultarlo
		con = DriverManager.getConnection("jdbc:mysql://localhost/" + bd, usuario, password);
	}
	
	private void cerrarConexion() {
		try {
			if (con != null)
				con.close();
		}catch (SQLException e) {
			System.out.println(e.getMessage());
		}
	}

	public int ejecutarDML(String sql) {
		try {
			establecerConexion();
			
			Statement stmt = con.createStatement();
			
			return stmt.executeUpdate(sql);
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		} finally { //el finally se ejecuta siempre
			cerrarConexion();
		}
		return -1;
	}
	
	public List<Object[]> leer(String sql) {
		Object[] fila;
		List<Object[]> res = new ArrayList<Object[]>();
		
		try {
			establecerConexion();
			
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery(sql);			
			ResultSetMetaData rsMetadata = rs.getMetaData();
			
			// Se rellena la primera fila con los nombres de las columnas
			fila = new Object[rsMetadata.getColumnCount()];
			for (int i = 0; i < rsMetadata.getColumnCount(); i++)
				// getColumnName: nombre de la columna en la tabla
				// getCOlumnLabel: nombr de la columna en la consulta
				fila[i] = rsMetadata.getColumnLabel(i + 1);
			res.add(fila);
			
			while (rs.next()) {
				fila = new Object[rsMetadata.getColumnCount()];
				for (int i = 0; i < rsMetadata.getColumnCount(); i++)
					fila[i] = rs.getObject(i + 1);
				res.add(fila);
			}
			
			return res;
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		} finally {
			cerrarConexion();
		}
		return null;
	}
	
}
