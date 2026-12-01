package Stack_05;
import java.util.Scanner;

public class Q4 {
    static int prec(char c) {
        if (c == '+' || c == '-') return 1;
        if (c == '*' || c == '/') return 2;
        if (c == '^') return 3;
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String exp = sc.next();
        char[] st = new char[exp.length()];
        int top = -1;
        StringBuilder out = new StringBuilder();

        for (int i = 0; i < exp.length(); i++) {
            char c = exp.charAt(i);
            if (Character.isLetterOrDigit(c)) {
                out.append(c);
            } else if (c == '(') {
                st[++top] = c;
            } else if (c == ')') {
                while (top != -1 && st[top] != '(') out.append(st[top--]);
                if (top != -1) top--;
            } else {
                while (top != -1 && prec(st[top]) >= prec(c)) out.append(st[top--]);
                st[++top] = c;
            }
        }
        while (top != -1) out.append(st[top--]);
        System.out.println(out.toString());
        sc.close();
    }
}