
package BankingDemo;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Scanner;

public class BankCustomer {
    private String customerName; 
    private String customerEmail;
    private long customerContact;
    private long accountID;
    private String accountType;
    private String accountStatus="Active";
    private double accountBalance;
    private LocalDateTime accountCreatedAt;

    static long accountCounter=0;
    long txCounter=0;
    
    Object[] allTransaction=new Object[1];
    BankTransaction txObj=new BankTransaction();
    
    long txRecordID;
    //customer account creation process
    
    
    Scanner sc=new Scanner(System.in);

    public double getAccountBalance() {
		return accountBalance;
	}

	public void setAccountBalance(double amount,String type) {
		if(type=="CR")
		{
		this.accountBalance = accountBalance+amount;
		}
		else 
		{
			this.accountBalance = accountBalance-amount;
		}
	}

	public long addAccount() {
        System.out.println("Enter your Name:");
        customerName=sc.nextLine();

        System.out.println("Enter your Email:");
        customerEmail=sc.nextLine();

        System.out.println("Enter your Contact No:");
        customerContact=sc.nextLong();
        sc.nextLine();

        System.out.println("Enter Account Type (SB / CA):");
        accountType=sc.nextLine();

        System.out.println("Enter Account Your Deposit Amount:");
        accountBalance=sc.nextDouble();
        sc.nextLine();

        accountCreatedAt=LocalDateTime.now();
        accountID=++accountCounter;
        
        txRecordID=txObj.addTransaction(accountID, accountBalance);
        ++txCounter;
        
//        txCounter=txRecordID;
        allTransaction[(int)txCounter-1]=txObj;
        
        System.out.println(Arrays.toString(allTransaction));

        return accountID;
    }

	@Override
	public String toString() {
		return "BankCustomer [customerName=" + customerName + ", customerEmail=" + customerEmail + ", customerContact="
				+ customerContact + ", accountID=" + accountID + ", accountType=" + accountType + ", accountStatus="
				+ accountStatus + ", accountBalance=" + accountBalance + ", accountCreatedAt=" + accountCreatedAt + "]";
	}
}
