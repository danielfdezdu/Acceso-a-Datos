package App;

import pojos.Customer;
import pojos.Customers;

public class Main {

	public static void main(String[] args) {
		Customer cliente = new Customer();
//		cliente.setCustomerId("CELLZ");
//		cliente.setCompanyName("IES Muralla Romana");
//		cliente.setContactName("Daniel Fernández Durán");
		
//		cliente.grabar();
		
		cliente.setCustomerId("ALFKI");
		cliente.leer();
		System.out.println(cliente);
		
		Customers clientes = new Customers();
		clientes.leer();
		clientes.forEach(System.out::println);
	}

}
