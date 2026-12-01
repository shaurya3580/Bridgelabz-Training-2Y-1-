package Assignment_2.Sorting_Algorithm;
import java.util.Scanner;

public class Q6 {
    public static void heapify(int[] arr, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        if (left < n && arr[left] > arr[largest]) {
            largest = left;
        }
        if (right < n && arr[right] > arr[largest]) {
            largest = right;
        }

        if (largest != i) {
            int swap = arr[i];
            arr[i] = arr[largest];
            arr[largest] = swap;

            heapify(arr, n, largest);
        }
    }

    public static void heapSort(int[] arr) {
        int n = arr.length;

        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        for (int i = n - 1; i > 0; i--) {
            int temp = arr[0];
            arr[0] = arr[i];
            arr[i] = temp;

            heapify(arr, i, 0);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of applicants: ");
        int n = sc.nextInt();
        int[] salaries = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter expected salary " + (i + 1) + ": ");
            salaries[i] = sc.nextInt();
        }

        heapSort(salaries);

        System.out.print("Sorted expected salaries: ");
        for (int i = 0; i < n; i++) {
            System.out.print(salaries[i] + " ");
        }
        System.out.println();
        sc.close();
    }
}