package FlightManagementSystem;

public class UPIPayment implements PaymentMethods
{

	@Override
	public boolean processPayment(double amount) {
		// TODO Auto-generated method stub
		displayMessage();
		System.out.println("UPI Payment process succesfully. Transaction amount:"+amount);
		return true;
	}

}
