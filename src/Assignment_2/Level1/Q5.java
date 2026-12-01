package Assignment_2.Level1;
// Q5.java
import java.util.Scanner;

public class Q5 {

    static void generateException(String text) {
        System.out.println(text.charAt(text.length()));   // StringIndexOutOfBoundsException
    }

    static void handleException(String text) {
        try {
            System.out.println(text.charAt(text.length()));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Caught StringIndexOutOfBoundsException: " + e.getMessage());
        } catch (RuntimeException e) {
            System.out.println("Caught RuntimeException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.next();

        // Step 1: program crashes here, uncomment to see the exception
        // generateException(text);

        // Step 2: exception handled
        handleException(text);
    }
}