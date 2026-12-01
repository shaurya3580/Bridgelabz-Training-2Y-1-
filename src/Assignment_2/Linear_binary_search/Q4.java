package Assignment_2.Linear_binary_search;
public class Q4 {
    public static void main(String[] args) {
        int n = 1000000;
        String word = "hello";

        StringBuffer sbuf = new StringBuffer();
        long startBuf = System.nanoTime();
        for (int i = 0; i < n; i++) {
            sbuf.append(word);
        }
        long endBuf = System.nanoTime();

        StringBuilder sb = new StringBuilder();
        long startBuilder = System.nanoTime();
        for (int i = 0; i < n; i++) {
            sb.append(word);
        }
        long endBuilder = System.nanoTime();

        System.out.println("StringBuffer Time (ms): " + (endBuf - startBuf) / 1000000);
        System.out.println("StringBuilder Time (ms): " + (endBuilder - startBuilder) / 1000000);
    }
}
