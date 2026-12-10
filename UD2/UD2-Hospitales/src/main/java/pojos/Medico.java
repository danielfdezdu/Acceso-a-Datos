package pojos;

import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import bd.BD;

public class Medico {

	// Ej 4
	public static ArrayList<Paciente> estadisticasMedico(int idMedico) {
		ArrayList<Paciente> pacientes = new ArrayList<>();

		try (CallableStatement cstmt = BD.con.prepareCall("{call pacientesPorMedico(?)}")) {

			cstmt.setInt(1, idMedico);
			cstmt.execute();

			ResultSet rs = cstmt.getResultSet();
			while (rs.next()) {
				pacientes.add(new Paciente(rs.getInt(1), rs.getString(2), rs.getDate(3).toLocalDate()));
			}

		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
		return pacientes;
	}
}
