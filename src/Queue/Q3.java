package Queue;
import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] price = new int[n];
        int[] span = new int[n];
        int[] st = new int[n];
        int top = -1;

        for (int i = 0; i < n; i++) price[i] = sc.nextInt();

        for (int i = 0; i < n; i++) {
            while (top != -1 && price[st[top]] <= price[i]) top--;
            span[i] = (top == -1) ? (i + 1) : (i - st[top]);
            st[++top] = i;
        }

        for (int i = 0; i < n; i++) System.out.print(span[i] + " ");
        System.out.println();
        sc.close();
    }
}