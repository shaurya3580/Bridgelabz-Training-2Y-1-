package Assignment_2.Level1;
// Q3.java
import java.util.Arrays;
import java.util.Scanner;

public class Q3 {

    static char[] getChars(String text) {
        char[] arr = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            arr[i] = text.charAt(i);
        }
        return arr;
    }

    static boolean compareArrays(char[] a, char[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) {
            if (a[i] != b[i]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.next();

        char[] userArr = getChars(text);
        char[] builtInArr = text.toCharArray();

        System.out.println("User-defined: " + Arrays.toString(userArr));
        System.out.println("toCharArray(): " + Arrays.toString(builtInArr));
        System.out.println("Both same: " + compareArrays(userArr, builtInArr));
    }
}

