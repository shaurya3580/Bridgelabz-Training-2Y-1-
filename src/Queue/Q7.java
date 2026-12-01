package Queue;
import java.util.Scanner;

public class Q7 {
    static void reverse(int[] q, int front, int rear) {
        if (front >= rear) return;
        int temp = q[front];
        q[front] = q[rear];
        q[rear] = temp;
        reverse(q, front + 1, rear - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] q = new int[n];
        for (int i = 0; i < n; i++) q[i] = sc.nextInt();

        reverse(q, 0, n - 1);
        for (int i = 0; i < n; i++) System.out.print(q[i] + " ");
        System.out.println();
        sc.close();
    }
}