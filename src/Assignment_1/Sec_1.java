package Assignment_1;
import java.util.Scanner;
public class Sec_1 {
    ;

    public class sec_1 {

        static boolean isPrime(int n) {
            for (int i = 2; (long) i * i <= n; i++) {
                if (n % i == 0) return false;
            }
            return true;
        }

        static long reverse(int n) {
            long rev = 0;
            boolean neg = n < 0;
            n = Math.abs(n);
            while (n > 0) {
                rev = rev * 10 + n % 10;
                n /= 10;
            }
            return neg ? -rev : rev;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("PC-1 Enter N: ");
            int n = sc.nextInt();
            System.out.println(isPrime(n) ? "Prime" : "Not Prime");

            System.out.print("PC-2 Enter N: ");
            int m = sc.nextInt();
            System.out.println(reverse(m));
        }
    }
}
