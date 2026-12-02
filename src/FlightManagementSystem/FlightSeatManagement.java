package FlightManagementSystem;
import java.util.Scanner;
public class FlightSeatManagement {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int [][] seats = new int[5][4];
		for(int i=0;i<5;i++) {
			
			for(int j=0;j<4;j++) {
				if(seats[i][j]==0) {
					System.out.print("[A]");
				}
				else {
					System.out.print("[B]");
				}
			}
			System.out.println("");
		}
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the Row Number [1-5]");
		int row=sc.nextInt();sc.nextLine();
		System.out.println("Enter the seat Number [1-4]");
		int seat=sc.nextInt();sc.nextLine();
		
		seats[row-1][seat-1]=1;
		
		for(int i=0;i<5;i++) {
			
			for(int j=0;j<4;j++) {
				if(seats[i][j]==0) {
					System.out.print("[A]");
				}
				else {
					System.out.print("[B]");
				}
			}
			System.out.println("");
		}
	}
}