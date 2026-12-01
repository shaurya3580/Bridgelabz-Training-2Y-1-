package Assignment_2.Linear_binary_search;
public class Q3 {
    public static void main(String[] args) {
        String[] arr = {"BTech ", "2nd Year ", "Java ", "Lab"};
        StringBuffer sb = new StringBuffer();

        for (String s : arr) {
            sb.append(s);
        }

        System.out.println("Concatenated String: " + sb.toString());
    }
}
