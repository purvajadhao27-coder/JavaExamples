
package bankingexample;

import java.util.Arrays;
import java.util.Scanner;

public class Demo3 {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Statement");
        String s = sc.nextLine();

        char[] c = s.toCharArray();

        System.out.println(c);
        System.out.println(Arrays.toString(c));
        System.out.println(Arrays.toString(s.toCharArray()));

        int countVowels = 0;

        for(int i = 0; i < c.length; i++) {
            if(c[i] == 'a' || c[i] == 'e' || c[i] == 'i' ||
               c[i] == 'o' || c[i] == 'u') {
                countVowels++;
            }
        }

        System.out.println("Total Vowels in the statement: " + countVowels);
    }
}
