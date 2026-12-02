package FlightManagementSystem;

public class Pilot extends Employee
{
	private String LicenseNo;
	private long FlightHours;
	
	
	public Pilot(String name, String email, long contactno, long employeeID, double salary, String licenseNo,
			long flightHours) {
		super(name, email, contactno, employeeID, salary);
		LicenseNo = licenseNo;
		FlightHours = flightHours;
	}


	@Override
	public String getRole() {
		// TODO Auto-generated method stub
		return "Pilot";
	}


	@Override
	public String toString() {
		return "Pilot [LicenseNo=" + LicenseNo + ", FlightHours=" + FlightHours + ", toString()=" + super.toString()
				+ "]";
	}
	
	
	
	
}