package Assignment_2.Linear_binary_search;
import java.util.Scanner;

public class Q6 {
    public static void main(String[] args) {
        String text = "java is fun and java is easy to learn java";
        String target = "java";
        Scanner sc = new Scanner(text);
        int count = 0;

        while (sc.hasNext()) {
            if (sc.next().equals(target)) {
                count++;
            }
        }

        sc.close();
        System.out.println("Count: " + count);
    }
}