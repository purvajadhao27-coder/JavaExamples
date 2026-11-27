
package BankingDemo;

import java.util.Arrays;
import java.util.Scanner;

public class BankAplication {

    public static void main(String[] args) {

        Object[] allCustomer=new Object[1]; // Store all customer objects
        Scanner sc=new Scanner(System.in); // Read user input
        char repeatMenu='Y'; // Control menu repetition

        do {
            // Display banking menu
            System.out.println("Select the choice:");
            System.out.println("1. Create Account");
            System.out.println("2. Withdrawal Amount");
            System.out.println("3. Deposit Amount");
            System.out.println("4. View Statement");
            System.out.println("5. Exit");
            System.out.println("Enter your choice:");

            int option=sc.nextInt(); // Read menu choice
            sc.nextLine();

            String msg=switch(option) {

                case 1 -> {
                    BankCustomer customer=new BankCustomer(); // Create customer object
                    long accID=customer.addAccount(); // Create new account

                    if(accID>1)
                    {
                        allCustomer=Arrays.copyOf(allCustomer,(int)accID); // Resize customer array
                    }

                    allCustomer[(int)accID-1]=customer; // Store customer object

                    yield "Your Account created Successfully! AccountID:"+accID;
                }

                case 2 -> {
                    System.out.println("Enter Your Account ID:");
                    long accountID=sc.nextLong(); // Read account ID
                    sc.nextLine();

                    BankCustomer customer=(BankCustomer)allCustomer[(int)accountID-1]; // Find customer

                    customer.allTransaction=Arrays.copyOf(
                        customer.allTransaction,
                        customer.allTransaction.length+1
                    ); // Increase transaction array size

                    BankTransaction result=new BankTransaction();
                    result=result.addTransaction("DR",accountID); // Create withdrawal transaction

                    double withdrawalAmount=result.getTxAmount(); // Store positive amount
                    result.setTxAmount(-withdrawalAmount); // Display amount as negative

                    customer.setAccountBalance(withdrawalAmount,"DR"); // Deduct from balance
                    customer.allTransaction[(int)customer.txCounter]=result; // Store transaction
                    customer.txCounter++; // Update transaction counter

                    for(Object data:customer.allTransaction)
                    {
                        System.out.println(data.toString()); // Display transactions
                    }

                    yield "Withdrawal Successful"; //yield – Returns a value from a method to the calling method.
                }

                case 3 -> {
                    System.out.println("Enter Your Account ID:");
                    long accountID=sc.nextLong(); // Read account ID
                    sc.nextLine();

                    BankCustomer customer=new BankCustomer();
                    customer=(BankCustomer)allCustomer[(int)accountID-1]; // Find customer

                    customer.allTransaction=Arrays.copyOf(
                        customer.allTransaction,
                        customer.allTransaction.length+1
                    ); // Increase transaction array size

                    BankTransaction result=new BankTransaction();
                    result=result.addTransaction("CR",accountID); // Create deposit transaction

                    customer.setAccountBalance(result.getTxAmount(),"CR"); // Add deposit amount
                    customer.allTransaction[(int)customer.txCounter]=result; // Store transaction
                    customer.txCounter++; // Increment transaction counter

                    for(Object data:customer.allTransaction)
                    {
                        System.out.println(data.toString()); // Display transactions
                    }

                    yield "Success";
                }
                
                case 4 ->
                {
                	System.out.println("Enter Your Account ID:");
                	long accID = sc.nextLong(); sc.nextLine();
                	
                	 BankCustomer customer=new BankCustomer();
                    customer=(BankCustomer)allCustomer[(int)accID-1];
                   
                    for(Object tx : customer.allTransaction)
                    {
                    	System.out.println(tx.toString());
                    	
                    }
                    System.out.println(customer.toString());
                    
                    yield"Success";
                   
                }

                default -> "Under Construction"; // Handle other choices
            };

            System.out.println(msg); // Display operation message

           
            // System.out.println(Arrays.deepToString(allCustomer));

            System.out.println("Do you wish to continue (Y/N):");
            repeatMenu=sc.nextLine().toUpperCase().charAt(0); // Read repeat choice

        } while(repeatMenu=='Y'); // Repeat menu if user enters Y
    }
}
