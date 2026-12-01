package Stack_05;
import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String exp = sc.next();
        int[] st = new int[exp.length()];
        int top = -1;

        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);
            if (Character.isDigit(c)) {
                st[++top] = c - '0';
            } else {
                int b = st[top--];
                int a = st[top--];
                if (c == '+') st[++top] = a + b;
                else if (c == '-') st[++top] = a - b;
                else if (c == '*') st[++top] = a * b;
                else if (c == '/') st[++top] = a / b;
            }
        }
        System.out.println(st[top]);
        sc.close();
    }
}