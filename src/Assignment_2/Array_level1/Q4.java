package Assignment_2.Array_level1;
import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;

        while (true) {
            if (index == 10) {
                break;
            }
            System.out.print("Enter a number (0 or negative to stop): ");
            double val = sc.nextDouble();
            if (val <= 0) {
                break;
            }
            numbers[index] = val;
            index++;
        }

        System.out.print("Entered numbers: ");
        for (int i = 0; i < index; i++) {
            System.out.print(numbers[i] + " ");
            total += numbers[i];
        }

        System.out.println("\nTotal sum: " + total);
        sc.close();
    }
}