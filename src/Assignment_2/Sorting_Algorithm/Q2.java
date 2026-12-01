package Assignment_2.Sorting_Algorithm;
import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of employees: ");
        int n = sc.nextInt();
        int[] empIds = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter employee ID " + (i + 1) + ": ");
            empIds[i] = sc.nextInt();
        }

        for (int i = 1; i < n; i++) {
            int key = empIds[i];
            int j = i - 1;

            while (j >= 0 && empIds[j] > key) {
                empIds[j + 1] = empIds[j];
                j--;
            }
            empIds[j + 1] = key;
        }

        System.out.print("Sorted employee IDs: ");
        for (int i = 0; i < n; i++) {
            System.out.print(empIds[i] + " ");
        }
        System.out.println();
        sc.close();
    }
}