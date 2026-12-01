package Stack_05;
import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] a = new int[n];
        int[] ans = new int[n];
        int[] st = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) a[i] = sc.nextInt();

        for (int i = n - 1; i >= 0; i--) {
            while (top != -1 && st[top] <= a[i]) top--;
            ans[i] = (top == -1) ? -1 : st[top];
            st[++top] = a[i];
        }

        for (int i = 0; i < n; i++) System.out.print(ans[i] + " ");
        System.out.println();
        sc.close();
    }
}