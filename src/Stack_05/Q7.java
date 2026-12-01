package Stack_05;
import java.util.Scanner;

public class Q7 {
    static void insertSorted(int[] st, int[] top, int x) {
        if (top[0] == -1 || st[top[0]] <= x) {
            st[++top[0]] = x;
            return;
        }
        int temp = st[top[0]--];
        insertSorted(st, top, x);
        st[++top[0]] = temp;
    }

    static void sortStack(int[] st, int[] top) {
        if (top[0] == -1) return;
        int temp = st[top[0]--];
        sortStack(st, top);
        insertSorted(st, top, temp);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] st = new int[n];
        int[] top = {-1};
        for (int i = 0; i < n; i++) st[++top[0]] = sc.nextInt();

        sortStack(st, top);
        while (top[0] != -1) System.out.print(st[top[0]--] + " ");
        System.out.println();
        sc.close();
    }
}