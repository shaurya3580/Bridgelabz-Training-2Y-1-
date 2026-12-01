package Assignment_2.Level1;

import java.util.Scanner;

public class Q1 {

    static boolean compareUsingCharAt(String a, String b) {
        if (a.length() != b.length()) return false;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String s1 = sc.next();
        System.out.print("Enter second string: ");
        String s2 = sc.next();

        boolean r1 = compareUsingCharAt(s1, s2);
        boolean r2 = s1.equals(s2);

        System.out.println("Using charAt(): " + r1);
        System.out.println("Using equals(): " + r2);
        System.out.println("Both results same: " + (r1 == r2));
    }
}