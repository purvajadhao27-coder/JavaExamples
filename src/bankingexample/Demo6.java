
package bankingexample;

import java.util.Scanner;
import java.util.Arrays;

public class Demo6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int totalSubjects;
        System.out.println("Enter the total subjects:");
        totalSubjects = sc.nextInt();

        double[] marks = new double[totalSubjects];
        double totalmarks = 0;

        for (int i = 0; i < totalSubjects; i++) {
            System.out.println("Enter marks for subject" + (i + 1));
            marks[i] = sc.nextDouble();
            totalmarks = totalmarks + marks[i];
        }

        System.out.println(Arrays.toString(marks));
        System.out.println("Average Marks: " + (totalmarks / totalSubjects));

    }
}
