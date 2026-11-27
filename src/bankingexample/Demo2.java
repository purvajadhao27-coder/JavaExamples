
package bankingexample;
import java.util.Scanner;

public class Demo2 {
public static void main(String[] args) {
		
		System.out.println("Select the choice:");
		System.out.println("1. Create Account");
		System.out.println("2. Withdrawal Amount");
		System.out.println("3. Deposit Amount");
		System.out.println("4. View Statement");
		System.out.println("5. Exit");
		
		Object[] accountDetails=new Object[8];
		
		Object[] text= {"Name","Email","ContactNo","Address","Deposit Amount (Min 500Rs)","Account Status","Account Type","CreationTime"};
		
		System.out.println("Enter your choice:");
		Scanner sc=new Scanner(System.in);
		
		int option=sc.nextInt(); sc.nextLine();
		
		String msg=switch(option)
		{
		case 1 -> 
		{
			for(int i=0;i<text.length;i++)
			{
				
			if(i== 5 || i==7)
			{
				continue;
			}
			
			System.out.println("Enter "+text[i]);
			if(i==2)
			{
			accountDetails[i]=sc.nextLong();sc.nextLine();
			}
			else if(i==4)
			{
				accountDetails[i]=sc.nextDouble();sc.nextLine();
			}
			else
			{
				accountDetails[i]=sc.nextLine();
			}
			
			}
			
			accountDetails[5]="Active";
			LocalDateTime creation=LocalDateTime.now();
			accountDetails[7]=creation;
			System.out.println(Arrays.toString(accountDetails));
			
			yield "Account Created Successfully!";
		}
		
		
			//System.out.println("Create Account is under construction");
			
		
		case 2 -> "Withdrawal Amount is under construction";
		
			//System.out.println("Withdrawal Amount is under construction");
		
		case 3 ->"Deposit Amount is under construction";
			//System.out.println("Deposit Amount is under construction");
		
		case 4 -> "view statement is under construction";
			//System.out.println("view statement is under construction");
		
		case 5 -> {
			System.exit(0);
			yield "System Exit";
		}
		default -> "Invalid Input try again!";
			//System.out.println("");
		
		
		};
		
		System.out.println(msg);
	}
}