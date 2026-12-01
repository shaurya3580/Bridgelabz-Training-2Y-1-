package Queue;
import java.util.Scanner;

public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] petrol = new int[n];
        int[] dist = new int[n];

        for (int i = 0; i < n; i++) {
            petrol[i] = sc.nextInt();
            dist[i] = sc.nextInt();
        }

        int total = 0, tank = 0, start = 0;
        for (int i = 0; i < n; i++) {
            int diff = petrol[i] - dist[i];
            total += diff;
            tank += diff;
            if (tank < 0) {
                start = i + 1;
                tank = 0;
            }
        }

        System.out.println(total >= 0 ? start : -1);
        sc.close();
    }
}