package FlightManagementSystem;

public class NetBankingPayment  implements PaymentMethods{

	@Override
	public boolean processPayment(double amount) {
		// TODO Auto-generated method stub
		displayMessage();
		System.out.println("NetBanking Payment process succesfully. Transaction amount:"+amount);
		return true;
	}
}
