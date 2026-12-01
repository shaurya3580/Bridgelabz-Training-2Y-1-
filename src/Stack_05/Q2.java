package Stack_05;
import java.util.Scanner;

public class Q2 {
    static boolean isBalanced(String str) {
        char[] st = new char[str.length()];
        int top = -1;
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            if (c == '(' || c == '{' || c == '[') {
                st[++top] = c;
            } else if (c == ')' || c == '}' || c == ']') {
                if (top == -1) return false;
                char open = st[top--];
                if ((c == ')' && open != '(') || (c == '}' && open != '{') || (c == ']' && open != '[')) {
                    return false;
                }
            }
        }
        return top == -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String expr = sc.next();
        System.out.println(isBalanced(expr) ? "Balanced" : "Not Balanced");
        sc.close();
    }
}