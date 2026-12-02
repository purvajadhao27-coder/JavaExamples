package bankingexample;

import java.util.Scanner;

public class Demo9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		
		StringBuilder sb=new StringBuilder();
		System.out.println("Enter The String");
		String s=sc.nextLine();
		StringBuilder sb1=new StringBuilder(s);
		sb.append(s);
		sb.reverse();
		if (sb.toString().equals(sb1.toString()))
		{
			System.out.println("Palindrom");
		}
		else 
		{
			System.out.println("Not a palindorme");
		}
		
	}

}
