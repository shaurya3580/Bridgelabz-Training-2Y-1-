package Assignment_2.Array_level1;
import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nums = new int[5];

        for (int i = 0; i < nums.length; i++) {
            System.out.print("Enter number " + (i + 1) + ": ");
            nums[i] = sc.nextInt();
        }

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > 0) {
                if (nums[i] % 2 == 0) {
                    System.out.println(nums[i] + " is Positive and Even.");
                } else {
                    System.out.println(nums[i] + " is Positive and Odd.");
                }
            } else if (nums[i] < 0) {
                System.out.println(nums[i] + " is Negative.");
            } else {
                System.out.println(nums[i] + " is Zero.");
            }
        }

        int first = nums[0];
        int last = nums[nums.length - 1];

        if (first == last) {
            System.out.println("First element (" + first + ") and last element (" + last + ") are equal.");
        } else if (first > last) {
            System.out.println("First element (" + first + ") is greater than last element (" + last + ").");
        } else {
            System.out.println("First element (" + first + ") is less than last element (" + last + ").");
        }

        sc.close();
    }
}