package Assignment_2.Level1;
// Q7.java
import java.util.Scanner;

public class Q7 {

    static void generateException(String text) {
        int num = Integer.parseInt(text);   // NumberFormatException
        System.out.println(num);
    }

    static void handleException(String text) {
        try {
            int num = Integer.parseInt(text);
            System.out.println(num);
        } catch (NumberFormatException e) {
            System.out.println("Caught NumberFormatException: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text (e.g. abc): ");
        String text = sc.next();

        // Step 1: program crashes here, uncomment to see the exception
        // generateException(text);

        // Step 2: exception handled
        handleException(text);
    }
}