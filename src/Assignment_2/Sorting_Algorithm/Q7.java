package Assignment_2.Sorting_Algorithm;
import java.util.Scanner;

public class Q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        int[] ages = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter age (10 to 18) for student " + (i + 1) + ": ");
            ages[i] = sc.nextInt();
        }

        int minAge = 10;
        int maxAge = 18;
        int range = maxAge - minAge + 1;

        int[] count = new int[range];
        for (int i = 0; i < n; i++) {
            count[ages[i] - minAge]++;
        }

        for (int i = 1; i < range; i++) {
            count[i] += count[i - 1];
        }

        int[] output = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            int age = ages[i];
            int pos = count[age - minAge] - 1;
            output[pos] = age;
            count[age - minAge]--;
        }

        System.out.print("Sorted student ages: ");
        for (int i = 0; i < n; i++) {
            System.out.print(output[i] + " ");
        }
        System.out.println();
        sc.close();
    }
}