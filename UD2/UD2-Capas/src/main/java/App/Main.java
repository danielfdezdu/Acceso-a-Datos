package App;

import pojos.Customer;

public class Main {

	public static void main(String[] args) {
		Customer cliente = new Customer();
		cliente.setCustomerId("DANI");
		cliente.setCompanyName("DANI S.L.");
		cliente.setContactName("Dani Tonto");
		
		cliente.grabar();
	}

}
