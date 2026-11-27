package BankingDemo;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Scanner;

public class BankDemo2 {

    public static void main(String[] args) {

        Object[] accountDetails = new Object[8];

        Object[] text = {"Name", "Email", "ContactNo", "Address", "Deposit Amount (Min 500Rs)", "Account Status", "Account Type", "CreationTime"};

        LocalDateTime txDateTime = LocalDateTime.now();
        String txType;
        double txAmount = 0.0;
        LocalDateTime creation;
        char txStatus = 'S';

        
        Object[] allTxStatement = new Object[1];

        char repeatMenu = 'N';

        Scanner sc = new Scanner(System.in);

        int txCounter = 0;

        do {

            System.out.println("Select the choice:");
            System.out.println("1. Create Account");
            System.out.println("2. Withdrawal Amount");
            System.out.println("3. Deposit Amount");
            System.out.println("4. View Statement");
            System.out.println("5. Exit");
            System.out.println("Enter your choice:");

            int option = sc.nextInt();
            sc.nextLine();

            String msg = switch (option) {

                case 1 -> {

                    for (int i = 0; i < text.length; i++) {

                        if (i == 5 || i == 7) {
                            continue;
                        }

                        System.out.println("Enter " + text[i]);

                        if (i == 2) {
                            accountDetails[i] = sc.nextLong();
                            sc.nextLine();
                        } else if (i == 4) {
                            accountDetails[i] = sc.nextDouble();
                            sc.nextLine();
                        } else {
                            accountDetails[i] = sc.nextLine();
                        }
                    }

                    accountDetails[5] = "Active";

                    creation = LocalDateTime.now();
                    accountDetails[7] = creation;

                    txType = "CR";
                    txAmount = (double) accountDetails[4];
                    txStatus = 'S';
                    
                    Object[] txStatement = new Object[4];
                    txStatement = new Object[4];
                    txStatement[0] = txDateTime;
                    txStatement[1] = txType;
                    txStatement[2] = txAmount;
                    txStatement[3] = txStatus;

                    allTxStatement = Arrays.copyOf(allTxStatement, txCounter + 1);
                    allTxStatement[txCounter] = txStatement;
                    txCounter++;

                    System.out.println(Arrays.toString(accountDetails));

                    yield "Account Created Successfully!";
                }

                case 2 -> {

                    System.out.println("Enter the amount for withdrawal:");

                    txAmount = sc.nextDouble();
                    sc.nextLine();

                    txType = "DR";
                    txStatus = 'S';

                    Object[] txStatement = new Object[4];
                    txStatement = new Object[4];
                    txStatement[0] = LocalDateTime.now();
                    txStatement[1] = txType;
                    txStatement[2] = txAmount;
                    txStatement[3] = txStatus;
                    
                    // Arrays.copyof is used to creating a copy of an array.
                    allTxStatement = Arrays.copyOf(allTxStatement, txCounter + 1);
                    allTxStatement[txCounter] = txStatement;
                    txCounter++;

                    accountDetails[4] = (double) accountDetails[4] - txAmount;

                    System.out.println("Account Balance: " + accountDetails[4]);

                    yield "Amount Withdrawal Successful!";
                }

                case 3 -> {

                    System.out.println("Enter the amount for Deposit:");

                    txAmount = sc.nextDouble();
                    sc.nextLine();

                    txType = "CR";
                    txStatus = 'S';

                    Object[] txStatement = new Object[4];
                    txStatement = new Object[4];
                    txStatement[0] = LocalDateTime.now();
                    txStatement[1] = txType;
                    txStatement[2] = txAmount;
                    txStatement[3] = txStatus;

                    allTxStatement = Arrays.copyOf(allTxStatement, txCounter + 1);
                    allTxStatement[txCounter] = txStatement;
                    txCounter++;

                    accountDetails[4] = (double) accountDetails[4] + txAmount;

                    System.out.println("Account Balance: " + accountDetails[4]);

                    yield "Deposit Successful!";
                }

                case 4 -> {

                    System.out.println(Arrays.deepToString(allTxStatement));

                    yield "Showing statement of the Account";
                }

                case 5 -> {

                    System.exit(0);

                    yield "System Exit";
                }

                default -> "Invalid Input try again!";
            };

            System.out.println(msg);

            System.out.println("Do you wish to continue (Y/N):");
            repeatMenu = sc.nextLine().charAt(0);

        } while (repeatMenu == 'Y');

        
    }
}