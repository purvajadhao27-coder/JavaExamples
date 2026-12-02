package BankingDemo;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.Scanner;

public class BankCustomer {

    // customer details properties
    private String customerName;
    private String customerEmail;
    private long customerContact;

    // customer account details properties
    private long accountID;
    private String accountType;
    private String accountStatus = "Active";
    private double accountBalance;
    private LocalDateTime accountCreatedAt;

    // static account counter variable
    static long accountCounter = 0;
    long txCounter = 0;

    Object[] allTransaction = new Object[1];
    BankTransaction txObj = new BankTransaction();

    long txRecordID;

    // Scanner object
    Scanner sc = new Scanner(System.in);

    // Customer account creation process
    public long addAccount() throws InvalidContactException {

        System.out.println("Enter Your Name :");
        customerName = sc.nextLine();

        System.out.println("Enter Your Email :");
        customerEmail = sc.nextLine();

        System.out.println("Enter Your Contact No:");
        String cc = sc.nextLine();

        if (!cc.matches("[0-9]+")) {
            throw new InvalidContactException(
                "Invalid Contact No. Should be Only Numbers Between 0-9"
            );
        } else {
            customerContact = Long.valueOf(cc);
        }

        // Account Details
        System.out.println("Enter Account Type (SB/CA):");
        accountType = sc.nextLine();

        System.out.println("Enter Your Deposit Amount :");
        accountBalance = sc.nextDouble();
        sc.nextLine();

        // Account Creation Date And Time
        accountCreatedAt = LocalDateTime.now();

        // Initialization of account ID
        accountID = ++accountCounter;

        // Add initial transaction
        txRecordID = txObj.addTransaction(accountID, accountBalance);

        ++txCounter;

        allTransaction[(int) txCounter - 1] = txObj;

        System.out.println(Arrays.toString(allTransaction));

        return accountID;
    }

    public double getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(double amount, String type) {

        if (type.equals("CR")) {
            this.accountBalance = accountBalance + amount;
        } else {
            this.accountBalance = accountBalance - amount;
        }
    }

    @Override
    public String toString() {
        return "BankCustomer [customerName=" + customerName
                + ", customerEmail=" + customerEmail
                + ", customerContact=" + customerContact
                + ", accountID=" + accountID
                + ", accountType=" + accountType
                + ", accountStatus=" + accountStatus
                + ", accountBalance=" + accountBalance
                + ", accountCreatedAt=" + accountCreatedAt + "]";
    }
}
