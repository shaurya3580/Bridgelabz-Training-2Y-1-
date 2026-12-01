package Assignment_2.Level2;
// Q1.java
import java.util.Scanner;

public class Q1 {

    static int findLength(String s) {
        int count = 0;
        try {
            while (true) {
                s.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
        }
        return count;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = sc.next();

        System.out.println("User-defined length: " + findLength(text));
        System.out.println("Built-in length(): " + text.length());
    }
}