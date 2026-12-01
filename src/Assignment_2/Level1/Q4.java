package Assignment_2.Level1;
// Q4.java
public class Q4 {

    static void generateException() {
        String text = null;
        System.out.println(text.length());   // NullPointerException
    }

    static void handleException() {
        String text = null;
        try {
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        // Step 1: program crashes here, uncomment to see the exception
        // generateException();

        // Step 2: refactored, exception handled
        handleException();
    }
}
