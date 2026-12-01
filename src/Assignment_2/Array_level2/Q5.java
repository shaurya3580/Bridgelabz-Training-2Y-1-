package Assignment_2.Array_level2;
import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        long number = sc.nextLong();

        boolean isNegative = false;
        if (number < 0) {
            isNegative = true;
            number = -number;
        }

        long tempNum = number;
        int count = 0;
        if (tempNum == 0) {
            count = 1;
        } else {
            while (tempNum != 0) {
                count++;
                tempNum = tempNum / 10;
            }
        }

        int[] digits = new int[count];
        long n = number;
        for (int i = 0; i < count; i++) {
            digits[i] = (int) (n % 10);
            n = n / 10;
        }

        int[] reversedDigits = new int[count];
        for (int i = 0; i < count; i++) {
            reversedDigits[i] = digits[count - 1 - i];
        }

        System.out.print("Reversed number digits: ");
        if (isNegative) {
            System.out.print("- ");
        }
        for (int i = 0; i < count; i++) {
            System.out.print(reversedDigits[i] + " ");
        }
        System.out.println();

        sc.close();
    }
}