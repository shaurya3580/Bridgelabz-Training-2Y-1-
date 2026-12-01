package Assignment_2.Linear_binary_search;
public class Q10 {
    public static void main(String[] args) {
        int[] arr = {10, 5, 0, -3, 8, -9};
        int ans = -1;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 0) {
                ans = i;
                break;
            }
        }

        System.out.println(ans);
    }
}