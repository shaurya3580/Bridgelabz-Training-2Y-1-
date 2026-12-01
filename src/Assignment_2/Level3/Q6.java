package Assignment_2.Level3;
import java.util.Scanner;

public class Q6 {
    public static String[] frequencyNestedLoops(String text) {
        char[] chars = text.toCharArray();
        int[] freq = new int[chars.length];

        for (int i = 0; i < chars.length; i++) {
            if (chars[i] == '0') {
                continue;
            }
            freq[i] = 1;

            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] == chars[j]) {
                    freq[i]++;
                    chars[j] = '0';
                }
            }
        }

        int validCount = 0;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0') {
                validCount++;
            }
        }

        String[] result = new String[validCount];
        int idx = 0;
        for (int i = 0; i < chars.length; i++) {
            if (chars[i] != '0') {
                result[idx] = chars[i] + " -> " + freq[i];
                idx++;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String[] output = frequencyNestedLoops(text);
        for (int i = 0; i < output.length; i++) {
            System.out.println(output[i]);
        }
        sc.close();
    }
}