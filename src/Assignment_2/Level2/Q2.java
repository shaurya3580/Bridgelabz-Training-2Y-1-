package Assignment_2.Level2;
// Q2.java
import java.util.Arrays;
import java.util.Scanner;

public class Q2 {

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

    static String[] splitText(String text) {
        int len = findLength(text);
        int count = 0;
        for (int i = 0; i < len; i++) {
            if (text.charAt(i) == ' ') count++;
        }

        int[] idx = new int[count + 2];
        idx[0] = -1;
        int k = 1;
        for (int i = 0; i < len; i++) {
            if (text.charAt(i) == ' ') idx[k++] = i;
        }
        idx[k] = len;

        String[] words = new String[count + 1];
        for (int w = 0; w <= count; w++) {
            String word = "";
            for (int i = idx[w] + 1; i < idx[w + 1]; i++) {
                word += text.charAt(i);
            }
            words[w] = word;
        }
        return words;
    }

    static boolean compareArrays(String[] a, String[] b) {
        if (a.length != b.length) return false;
        for (int i = 0; i < a.length; i++) {
            if (!a[i].equals(b[i])) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();

        String[] userWords = splitText(text);
        String[] builtInWords = text.split(" ");

        System.out.println("User-defined: " + Arrays.toString(userWords));
        System.out.println("Built-in split(): " + Arrays.toString(builtInWords));
        System.out.println("Both same: " + compareArrays(userWords, builtInWords));
    }
}