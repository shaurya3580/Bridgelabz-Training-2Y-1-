package Stack_05;
import java.util.Scanner;

public class Q3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        char[] st = new char[s.length()];
        int top = -1;
        for (int i = 0; i < s.length(); i++) {
            st[++top] = s.charAt(i);
        }
        while (top != -1) {
            System.out.print(st[top--]);
        }
        System.out.println();
        sc.close();
    }
}