package FlightManagementSystem;

public class FlightManagementApplication {
	public static void main(String[] args) {
		Person[] p=new Person[5];
		
		Person employee=new Employee("Prapti", "Prapti@gmail.com",93832847,101,9999); //UpCasting
		Person employee1=new Employee("Purva", "P@gmail.com", 742398423,102,120000);
		Person customer=new Customer("Ameer", "A@gmail.com",93832847,1011);
		Person pilot=new Pilot("samksha", "s@gmail.com",93792382,102,9999.9,"dhfjkrtn",234);
		Person pilot1=new Pilot("Prachi", "P@gmail.com",93832847,101,9999.9,"dhfgktnkw",235);
		
		p[0]=employee1;
		p[1]=customer;
		p[2]=pilot;
		p[3]=pilot1;
		p[4]=employee;
		
		
		for(Person x:p) {  //person is the classx is the object.
			if(x.getRole().equals("Employee")) {
				System.out.println(x.toString());
				}
		}
		
		
		PaymentMethods.displayPaymentRules();
		
		PaymentMethods pm=new UPIPayment();
		boolean result=pm.processPayment(5000);
		System.out.println(result);
		
		PaymentMethods pm1=new NetBankingPayment();
		boolean result1=pm1.processPayment(30000);
		System.out.println(result1);
		
        PaymentMethods pm2=new Card();		
		boolean result2=pm2.processPayment(20000);
		System.out.println(result);
		
        PaymentMethods pm3=new CashPayment();		
		boolean result3=pm3.processPayment(35000);
		System.out.println(result3);
			
	}
}