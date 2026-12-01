package Assignment_2.Level2;
// Q3.java
import java.util.Scanner;

public class Q3 {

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

    static String[][] wordsWithLength(String[] words) {
        String[][] result = new String[words.length][2];
        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text: ");
        String text = sc.nextLine();

        String[][] data = wordsWithLength(splitText(text));

        System.out.println("Word\t\tLength");
        for (int i = 0; i < data.length; i++) {
            int length = Integer.parseInt(data[i][1]);
            System.out.println(data[i][0] + "\t\t" + length);
        }
    }
}
