package Assignment_2.Linear_binary_search;
import java.util.Scanner;

public class Q9 {
    public static void main(String[] args) {
        int n = 1000000;
        String str = "hello";

        StringBuilder sb = new StringBuilder();
        long t1 = System.nanoTime();
        for (int i = 0; i < n; i++) {
            sb.append(str);
        }
        long t2 = System.nanoTime();

        StringBuffer sbuf = new StringBuffer();
        long t3 = System.nanoTime();
        for (int i = 0; i < n; i++) {
            sbuf.append(str);
        }
        long t4 = System.nanoTime();

        System.out.println("StringBuilder (ms): " + (t2 - t1) / 1000000);
        System.out.println("StringBuffer (ms):  " + (t4 - t3) / 1000000);

        String sampleData = "java data structures and algorithms practice";

        long start1 = System.nanoTime();
        int words1 = 0;
        Scanner sc1 = new Scanner(sampleData);
        while (sc1.hasNext()) {
            sc1.next();
            words1++;
        }
        sc1.close();
        long end1 = System.nanoTime();

        long start2 = System.nanoTime();
        int words2 = 0;
        Scanner sc2 = new Scanner(sampleData);
        while (sc2.hasNext()) {
            sc2.next();
            words2++;
        }
        sc2.close();
        long end2 = System.nanoTime();

        System.out.println("First scan -> Words: " + words1 + ", Time (ms): " + (end1 - start1) / 1000000);
        System.out.println("Second scan -> Words: " + words2 + ", Time (ms): " + (end2 - start2) / 1000000);
    }
}