package pojos;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;

import bd.BD;
import bd.ConnectionPool;

public class Paciente {

	private int id;
	private String nombre;
	private LocalDate fecha;
	private static int id_AutoIncremento;
	
	public enum ESTADO {
		NO_EXISTE_PACIENTE,
		NO_EXISTE_HABITACION,
		NO_HAY_SITIO,
		PACIENTE_YA_INGRESADO,
		ERROR_BD,
		OK
	}
	
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public LocalDate getFecha() {
		return fecha;
	}


	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	

	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public Paciente(int id, String nombre, LocalDate fecha) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.fecha = fecha;
	}


	public static boolean existePaciente(int paciente) throws Exception {
		boolean res = false;
		try(ConnectionPool pool = new ConnectionPool("","","",0);
				Connection con = pool.getConnection();
				CallableStatement cstmt = con.prepareCall(
						"{? = call existePaciente(?)}")){
				cstmt.setInt(2, paciente);
				cstmt.registerOutParameter(1, Types.TINYINT);
				cstmt.execute();
				
				res = cstmt.getInt(1) == 1;
			} catch (SQLException | InterruptedException e) {
				System.out.println(e.getMessage());
			}
		return res;
	}

	//Ej 2
	
	public static int hacerIngreso(int paciente, LocalDate fecha, int habitacion) throws Exception {
		int clave = -1;
		
		try {
			// Comienzo de la transacción
			BD.con.setAutoCommit(false);

			// Se bloquea la habitación para que ninguna otra aplicación haga uso de ella
			try (PreparedStatement pstmt = BD.con.prepareStatement(
					"""
				SELECT *
				FROM Habitacion
				WHERE hab_Numero = ?
				FOR UPDATE	
				""")){
				pstmt.setInt(1, habitacion);
				pstmt.execute();
			} catch (SQLException e) {
				System.out.println(e.getMessage());
			}
			
			if (existePaciente(paciente)
					&& Habitacion.existeHabitacion(habitacion)
					&& Habitacion.hayPlazasLibres(habitacion)) {

				try (PreparedStatement pstmt = BD.con.prepareStatement("""
						INSERT INTO Ingreso
							(ing nhDoente, ing dataIngreso, ing numHabitacion)
						VALUES
							(?, ?, ?)
						""", Statement.RETURN_GENERATED_KEYS)) {

					pstmt.setInt(1, paciente);
					pstmt.setDate(2, Date.valueOf(fecha));
					pstmt.setInt(3, habitacion);

					pstmt.executeUpdate();
					BD.con.commit(); // Confirmación de la transacción

					ResultSet rs = pstmt.getGeneratedKeys();
					rs.next();
					clave = rs.getInt(1);

				} catch (SQLException e) {
					System.out.println(e.getMessage());
					BD.con.rollback(); // Se deshace la transacción
				}
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		} finally {
			BD.con.setAutoCommit(true);
		}
		return clave;
	}
	
	//Ej 3
	
	public static ESTADO hacerIngreso2(int paciente, LocalDate fecha, int habitacion) throws Exception {
		ESTADO estado = ESTADO.OK;

		try {
			// Comienzo de la transacción
			BD.con.setAutoCommit(false);

			try (PreparedStatement pstmt = BD.con.prepareStatement(
					"""
				SELECT *
				FROM Habitacion
				WHERE hab_Numero = ?
				FOR UPDATE	
				""")){
				pstmt.setInt(1, habitacion);
				pstmt.execute();
			} catch (SQLException e) {
				System.out.println(e.getMessage());
			}
			
			if (!existePaciente(paciente))
				estado = ESTADO.NO_EXISTE_PACIENTE;
			else if (!Habitacion.existeHabitacion(habitacion))
				estado = ESTADO.NO_EXISTE_HABITACION;
			else if (!Habitacion.hayPlazasLibres(habitacion))
				estado = ESTADO.NO_HAY_SITIO;
			else {
				try (PreparedStatement pstmt = BD.con.prepareStatement("""
						INSERT INTO Ingreso
							(ing nhDoente, ing dataIngreso, ing numHabitacion)
						VALUES
							(?, ?, ?)
						""", Statement.RETURN_GENERATED_KEYS)) {

					pstmt.setInt(1, paciente);
					pstmt.setDate(2, Date.valueOf(fecha));
					pstmt.setInt(3, habitacion);

					pstmt.executeUpdate();
					BD.con.commit(); // Confirmación de la transacción

					ResultSet rs = pstmt.getGeneratedKeys();
					rs.next();
					id_AutoIncremento = rs.getInt(1);

				} catch (SQLException e) {
					System.out.println(e.getMessage());
					estado = ESTADO.ERROR_BD;
					BD.con.rollback(); // Se deshace la transacción
				}
			}
		} catch (SQLException e) {
			System.out.println(e.getMessage());
		} finally {
			BD.con.setAutoCommit(true);
		}
		return estado;
	}
	
	public static boolean borrar(int idPaciente) throws Exception {
		boolean res = true;
		
		try {
			BD.con.setAutoCommit(false);
			
			if (existePaciente(idPaciente)) {
				borrarTratamientos(idPaciente);
				borrarIngresos(idPaciente);
				borrarPaciente(idPaciente);
				BD.con.commit();
			} else {
				res = false;
			}
		} catch (SQLException e) {
			try {
				BD.con.rollback();
				res = false;
			} catch (SQLException e1) {
				System.out.println(e1.getMessage());
			}
		} finally {
			try {
				BD.con.setAutoCommit(true);
			} catch (SQLException e2) {
				System.out.println(e2.getMessage());
			}
		}
		
		return res;
	}
	
	// Métodos privados
	
	private static void borrarPaciente(int idPaciente) throws SQLException {
		try (PreparedStatement pstmt = BD.con.prepareStatement("""
				DELETE
				FROM ingreso
				WHERE doe_numHistoria = ?
			""")) {
			pstmt.setInt(1, idPaciente);
			pstmt.executeUpdate();
		}	
	}
	
	private static void borrarTratamientos(int idPaciente) throws SQLException {
		try (PreparedStatement pstmt = BD.con.prepareStatement("""
				DELETE t
				FROM tratamento t INNER JOIN ingreso i on t.tra_idIngreso = i.ing_id
				WHERE i.ing_nhDoente = ?
			""")) {
			pstmt.setInt(1, idPaciente);
			pstmt.executeUpdate();
		}	
	}
	
	private static void borrarIngresos(int idPaciente) throws SQLException {
		try (PreparedStatement pstmt = BD.con.prepareStatement("""
				DELETE
				FROM ingreso
				WHERE ing_nhDoente = ?
			""")) {
			pstmt.setInt(1, idPaciente);
			pstmt.executeUpdate();
		}	
	}
	
}
