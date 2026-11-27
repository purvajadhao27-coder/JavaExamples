
package bankingexample;
import java.util.Scanner;

public class Demo{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Select the choice:");
        System.out.println("1. Create Account");
        System.out.println("2. Withdraw Amount");
        System.out.println("3. Deposit Amount");
        System.out.println("4. View Statement");
        System.out.println("5. Exit");

        int option = sc.nextInt();

        switch(option) {
            case 1: {
                System.out.println("Create your account");
                break;
            }
            case 2: {
                System.out.println("Withdraw amount");
                break;
            }
            case 3: {
                System.out.println("Deposit amount");
                break;
            }
            case 4: {
                System.out.println("View statement");
                break;
            }
            case 5: {
                System.out.println("Exit");
                break;
            }
            default: {
                System.out.println("Invalid input");
            }
        }
    }
}
