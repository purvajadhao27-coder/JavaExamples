package FlightManagementSystem;

public class Employee extends Person{
	private long EmployeeID;
	private double Salary;
	
	
	
	public Employee(String name, String email, long contactno, long employeeID, double salary) {
		super(name, email, contactno);
		EmployeeID = employeeID;
		Salary = salary;
	}

	
	@Override
	public String getRole() {
		// TODO Auto-generated method stub
		return "Employee";
	}


	@Override
	public String toString() {
		return "Employee [EmployeeID=" + EmployeeID + ", Salary=" + Salary + ", toString()=" + super.toString() + "]";
	}
	
	
	
}