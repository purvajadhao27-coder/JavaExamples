
package bankingexample;
import java.util.Scanner;

public class Demo1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // inhanced switch 
        System.out.println("Select the choice:");
        System.out.println("1. Create Account");
        System.out.println("2. Withdraw Amount");
        System.out.println("3. Deposit Amount");
        System.out.println("4. View Statement");
        System.out.println("5. Exit");

        System.out.println("Enter your choice");
        int option = sc.nextInt();

        switch(option) {
            case 1 -> {
                System.out.println("Create your account is under construction");
            }
            case 2 -> {
                System.out.println("Withdrawal amount is under construction");
            }
            case 3 -> {
                System.out.println("Deposit amount is under construction");
            }
            case 4 -> {
                System.out.println("View statement is under construction");
            }
            case 5 -> {
                System.exit(0);
            }
            default -> {
                System.out.println("Invalid input try again!!");
            }
        }
    }
}
