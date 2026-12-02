package FlightManagementSystem;

public class Card implements PaymentMethods{

	@Override
	public boolean processPayment(double amount) {
		// TODO Auto-generated method stub
		displayMessage();
		System.out.println("Cash Payment process succesfully. Transaction amount:"+amount);
		return true;
	}

}
