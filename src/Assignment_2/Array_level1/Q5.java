package Assignment_2.Array_level1;
import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        int[] multiplicationResult = new int[4];

        int idx = 0;
        for (int i = 6; i <= 9; i++) {
            multiplicationResult[idx] = number * i;
            idx++;
        }

        idx = 0;
        for (int i = 6; i <= 9; i++) {
            System.out.println(number + " * " + i + " = " + multiplicationResult[idx]);
            idx++;
        }

        sc.close();
    }
}
