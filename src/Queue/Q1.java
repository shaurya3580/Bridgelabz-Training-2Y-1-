package Queue;
import java.util.Scanner;

public class Q1 {
    int[] s1 = new int[50];
    int[] s2 = new int[50];
    int t1 = -1, t2 = -1;

    void enqueue(int x) {
        if (t1 < 49) s1[++t1] = x;
    }

    int dequeue() {
        if (t2 == -1) {
            while (t1 != -1) s2[++t2] = s1[t1--];
        }
        return (t2 == -1) ? -1 : s2[t2--];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Q1 q = new Q1();
        while (true) {
            int ch = sc.nextInt();
            if (ch == 1) q.enqueue(sc.nextInt());
            else if (ch == 2) System.out.println(q.dequeue());
            else break;
        }
        sc.close();
    }
}