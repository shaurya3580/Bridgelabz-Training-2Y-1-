package Stack_05;
import java.util.Scanner;

public class Q1 {
    int[] st = new int[50];
    int[] minSt = new int[50];
    int top = -1;

    void push(int x) {
        if (top == 49) return;
        top++;
        st[top] = x;
        minSt[top] = (top == 0 || x < minSt[top - 1]) ? x : minSt[top - 1];
    }

    void pop() {
        if (top == -1) return;
        top--;
    }

    void peek() {
        if (top != -1) System.out.println(st[top]);
    }

    void getMin() {
        if (top != -1) System.out.println(minSt[top]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Q1 s = new Q1();
        while (true) {
            int ch = sc.nextInt();
            if (ch == 1) s.push(sc.nextInt());
            else if (ch == 2) s.pop();
            else if (ch == 3) s.peek();
            else if (ch == 4) s.getMin();
            else break;
        }
        sc.close();
    }
}