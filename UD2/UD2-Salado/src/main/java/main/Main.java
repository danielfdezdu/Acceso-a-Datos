package main;

import java.util.Scanner;

import pojos.Usuario;

public class Main {

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		int opc;
		do {
			System.out.println("1. Nuevo usuario");
			System.out.println("2. Validar usuario");
			System.out.println("3. Salir");
			System.out.print("Opción: ");
			opc = in.nextInt();
			in.nextLine();
			
			if (opc == 1) {
				Usuario usuario = new Usuario();
				System.out.print("Nombre: ");
				usuario.setNombre(in.nextLine());
				System.out.print("Contraseña: ");
				usuario.setContraseña(in.nextLine());
				
				if (usuario.add())
					System.out.println("Usuario grabado correctamente");
				else
					System.out.println("No se pudo grabar el usuario");
			} else if (opc == 2) {
				Usuario usuario = new Usuario();
				System.out.print("Nombre: ");
				usuario.setNombre(in.nextLine());
				System.out.print("Contraseña: ");
				usuario.setContraseña(in.nextLine());
				
				if (usuario.validar())
					System.out.println("Usuario identificado correctamente");
				else
					System.out.println("Error de validación");

			} else if (opc != 3){
				System.out.println("Opción errónea");
			}
		} while (opc != 3);
	}

}