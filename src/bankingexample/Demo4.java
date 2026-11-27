
package bankingexample;

import java.util.Arrays;
import java.util.Scanner;

public class Demo4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Statement");
        String s = sc.nextLine();

        String[] s1 = s.split(" ");

        System.out.println(Arrays.toString(s1));

        int countVowels = 0;

        for(int i = 0; i < s1.length; i++) {
            char[] c = s1[i].toCharArray();

            for(int j = 0; j < c.length; j++) {
                if(c[j] == 'a' || c[j] == 'e' || c[j] == 'i' ||
                   c[j] == 'o' || c[j] == 'u') {
                    countVowels++;
                }
            }
        }

        System.out.println("Total Vowels in the statement: " + countVowels);
    }
}
