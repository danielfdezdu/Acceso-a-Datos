package app;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Properties;

import bd.BD;
import bd.ConnectionPool;
import pojos.Paciente;

public class Main {

	private static String[] getDataConnection() {
		Properties properties = new Properties();
		String[] data = null;
		
		try (FileInputStream fis = new FileInputStream("datos/bd.properties")){
			properties.load(fis);
			
			data = new String[3];
			data[0] = properties.getProperty("db.url");
			data[1] = properties.getProperty("db.user");
			data[2] = properties.getProperty("db.password");
			
		} catch (FileNotFoundException e) {
			System.out.println(e.getMessage());
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
		
		return data;
	}
	
	public static void main(String[] args) {
		String[] data = getDataConnection();
		
		try (ConnectionPool pool = new ConnectionPool(data[0], data[1], data[2], 5)) {
			try {
				BD.con = pool.getConnection();
			
				if(Paciente.existePaciente(1))
					System.out.println("Existe");
				else
					System.out.println("No existe");
//				Medico
//					.estadisticasMedico(1)
//					.forEach(System.out::println);
			} catch (InterruptedException e) {
				System.out.println(e.getMessage());
			} finally {
				pool.releaseConnection(BD.con);
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		
	}

}
