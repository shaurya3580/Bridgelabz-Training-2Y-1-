package Assignment_1;
import java.util.Scanner;

public class sec_2 {


        static boolean isPrime(int n) {
            int i = 2;
            while ((long) i * i <= n) {
                if (n % i == 0) return false;
                i++;
            }
            return true;
        }

        static long reverse(int n) {
            long rev = 0;
            while (n > 0) {
                int digit = n % 10;
                rev = rev * 10 + digit;
                n = n / 10;
            }
            return rev;
        }

        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);

            System.out.print("FC-1 Enter N: ");
            int n = sc.nextInt();
            System.out.println(isPrime(n) ? "Prime" : "Not Prime");

            System.out.print("FC-2 Enter N: ");
            int m = sc.nextInt();
            System.out.println(reverse(m));
        }
    }

