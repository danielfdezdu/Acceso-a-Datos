package pojos;

import java.util.ArrayList;

import capaDAO.DAOmySql;

public class Customer {
	private String customerId;
	private String companyName;
	private String contactName;
	
	private DAOmySql dao = new DAOmySql("northwind", "root", "");

	public String getCustomerId() {
		return customerId;
	}

	public void setCustomerId(String customerId) {
		this.customerId = customerId;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getContactName() {
		return contactName;
	}

	public void setContactName(String contactName) {
		this.contactName = contactName;
	}

	public Customer(String customerId, String companyName, String contactName) {
		this.customerId = customerId;
		this.companyName = companyName;
		this.contactName = contactName;
	}
	
	public Customer() {}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Customer [customerId=");
		builder.append(customerId);
		builder.append(", companyName=");
		builder.append(companyName);
		builder.append(", contactName=");
		builder.append(contactName);
		builder.append("]");
		return builder.toString();
	}
	
	public boolean grabar() {
		String sql = """
				INSERT INTO Customers
					(CustomerID, CompanyName, ContactName)
				VALUES
					('""" + this.customerId + "', " +
					"'" + this.companyName + "', " +
					"'" + this.contactName + "')";
		return dao.ejecutarDML(sql) > 0;
	}
	
	public boolean leer() {
		String sql = """
			SELECT CustomerID, CompanyName, ContactName
			FROM Customers
			WHERE CustomerID = 	'""" + this.customerId + "'";
		ArrayList<Object[]> res = (ArrayList<Object[]>) dao.leer(sql);
		
		if (res.size() == 1) // Viene solo la cabecera
			return false;
		else {
			this.companyName = (String) res.get(1)[1];
			this.companyName = (String) res.get(1)[2];
			
			return true;
		}
		
	}
	
}
