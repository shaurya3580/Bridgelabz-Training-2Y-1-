package Assignment_2.Linear_binary_search;
public class Q11 {
    public static void main(String[] args) {
        String[] sentences = {
                "Data structures are important.",
                "Linear search checks elements one by one.",
                "Java is widely used."
        };
        String word = "Linear";
        String ans = "Not Found";

        for (String s : sentences) {
            if (s.contains(word)) {
                ans = s;
                break;
            }
        }

        System.out.println(ans);
    }
}