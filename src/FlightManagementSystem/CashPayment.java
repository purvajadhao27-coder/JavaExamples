package FlightManagementSystem;

public class CashPayment implements PaymentMethods{

	@Override
	public boolean processPayment(double amount) {
		// TODO Auto-generated method stub
		displayMessage();
		System.out.println("CashPayment Payment process succesfully. Transaction amount:"+amount);
		return true;
	}

}
