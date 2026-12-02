package FlightManagementSystem;

public interface PaymentMethods {

	double MIN_AMOUNT=100;
	double MAX_AMOUNT=200000;
	
	public boolean processPayment(double amount); // succes or failed
	
	public default void displayMessage() {
		System.out.println("Payment  process started...");
	}
	
	public static void displayPaymentRules()
	{
		System.out.println("min Payment:"+MIN_AMOUNT);
		System.out.println("max payment:"+MAX_AMOUNT);
	}
}
