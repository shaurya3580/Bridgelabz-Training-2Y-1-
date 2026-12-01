package Assignment_2.Linear_binary_search;
import java.util.Scanner;

public class Q8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder saved = new StringBuilder();

        while (sc.hasNextLine()) {
            String line = sc.nextLine();
            if (line.equalsIgnoreCase("exit")) {
                break;
            }
            saved.append(line).append("\n");
        }

        System.out.println("Saved Input:\n" + saved.toString());
        sc.close();
    }
}