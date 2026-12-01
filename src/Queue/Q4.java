package Queue;
import java.util.Scanner;

public class Q4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        int k = sc.nextInt();

        int[] dq = new int[n];
        int front = 0, rear = -1;

        for (int i = 0; i < n; i++) {
            while (front <= rear && dq[front] <= i - k) front++;
            while (front <= rear && a[dq[rear]] <= a[i]) rear--;
            dq[++rear] = i;
            if (i >= k - 1) System.out.print(a[dq[front]] + " ");
        }
        System.out.println();
        sc.close();
    }
}