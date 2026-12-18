package pojos;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Types;

import bd.ConnectionPool;

public class Habitacion {

	public static boolean hayPlazasLibres(int numHabitacion) throws Exception {
		boolean res = false;
		try(ConnectionPool pool = new ConnectionPool("","","",0);
				Connection con = pool.getConnection();
				CallableStatement cstmt = con.prepareCall(
						"{? = call hayCamaLibre(?)}")){
				cstmt.setInt(2, numHabitacion);
				cstmt.registerOutParameter(1, Types.TINYINT);
				cstmt.execute();
				
				res = cstmt.getInt(1) == 1;
			} catch (SQLException | InterruptedException e) {
				System.out.println(e.getMessage());
			}
		return res;
	}
	
	public static boolean existeHabitacion(int numHabitacion) throws Exception {
		boolean res = false;
		try(ConnectionPool pool = new ConnectionPool("","","",0);
				Connection con = pool.getConnection();
				CallableStatement cstmt = con.prepareCall(
						"{? = call existeHabitacion(?)}")){
				cstmt.setInt(2, numHabitacion);
				cstmt.registerOutParameter(1, Types.TINYINT);
				cstmt.execute();
				
				res = cstmt.getInt(1) == 1;
			} catch (SQLException | InterruptedException e) {
				System.out.println(e.getMessage());
			}
		return res;
	}
}
