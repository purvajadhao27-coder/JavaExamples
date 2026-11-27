
package BankingDemo;

import java.time.LocalDateTime;
import java.util.Scanner;

public class BankTransaction {
	
	static long txCounter=0;
	private long txID=0;
	private long accID;
	private LocalDateTime txDateTime;
	private String txType;
	private double txAmount;
	private char txStatus='S';
	
	public BankTransaction addTransaction(String type,long id)
	{
		BankTransaction txObj=new BankTransaction();


		
		txObj.txID=++txCounter;
		Scanner sc=new Scanner(System.in);
		
		String txprint=(type=="CR")?"Deposit":"Withdraw";
		
		System.out.println("Enter "+txprint+"amount: ");
		txObj.txAmount=sc.nextDouble();sc.nextLine();
		
		
		txObj.txType=type;
		txObj.txDateTime=LocalDateTime.now();
		txObj.txStatus='S';
	
		
		txObj.accID=id;
		
		return txObj;
	}
	
	public long addTransaction(long ID, double amount)
	{	
//			++txCounter;
			txType="CR";
			txID=txCounter;
			txDateTime=LocalDateTime.now();
			txStatus='S';
			txAmount=amount;
			accID=ID;


			return txID;
	}


	@Override
	public String toString() {
		return "BankTransaction [txID=" + txID + ", accID=" + accID + ", txDateTime=" + txDateTime + ", txType="
				+ txType + ", txAmount=" + txAmount + ", txStatus=" + txStatus + "]";
	}


	public double getTxAmount() {
		return txAmount;
	}


	public void setTxAmount(double txAmount) {
		this.txAmount = txAmount;
	}
	
	


}