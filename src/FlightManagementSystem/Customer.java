package FlightManagementSystem;

public class Customer extends Person 
{
	private long CustomerID;
	
	/**
	 * @param name
	 * @param email
	 * @param contactno
	 * @param customerID
	 */
	public Customer(String name, String email, long contactno, long customerID) {
		super(name, email, contactno);
		CustomerID = customerID;
	}
	
	@Override
	public String getRole() {
		// TODO Auto-generated method stub
		return "Customer";
	}

	@Override
	public String toString() {
		return "Customer [CustomerID=" + CustomerID + ", toString()=" + super.toString() + "]";
	}
	
	
	
}