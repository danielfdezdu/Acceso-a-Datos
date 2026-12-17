package pojos;

import java.util.ArrayList;

import capaDAO.DAOmySql;

public class Customers extends ArrayList<Customer>{
	private DAOmySql dao = new DAOmySql("northwind", "root", "");
	
	public boolean leer() {
		Customer customer;
		String sql = """
			SELECT CustomerID, CompanyName, ContactName
			FROM Customers
		""";
		
		ArrayList<Object[]> res = (ArrayList<Object[]>)dao.leer(sql);
		
		if (res == null)
			return false;
		
		for(int i = 1; i < res.size(); i++) {
			customer = new Customer();
			
			customer.setCustomerId((String)res.get(i)[0]);
			customer.setCompanyName((String)res.get(i)[1]);
			customer.setContactName((String)res.get(i)[2]);
			
			this.add(customer);
		}
		return true;
	}

}
