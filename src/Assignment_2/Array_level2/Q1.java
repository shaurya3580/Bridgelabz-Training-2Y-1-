package Assignment_2.Array_level2;
import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] salary = new double[10];
        double[] yearsOfService = new double[10];
        double[] bonus = new double[10];
        double[] newSalary = new double[10];

        double totalBonus = 0.0;
        double totalOldSalary = 0.0;
        double totalNewSalary = 0.0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Enter salary and years of service for employee " + (i + 1) + ": ");
            double sal = sc.nextDouble();
            double yrs = sc.nextDouble();

            if (sal <= 0 || yrs < 0) {
                System.out.println("Invalid salary or years of service. Enter again.");
                i--;
                continue;
            }

            salary[i] = sal;
            yearsOfService[i] = yrs;
        }

        for (int i = 0; i < 10; i++) {
            double rate;
            if (yearsOfService[i] > 5) {
                rate = 0.05;
            } else {
                rate = 0.02;
            }

            bonus[i] = salary[i] * rate;
            newSalary[i] = salary[i] + bonus[i];

            totalBonus += bonus[i];
            totalOldSalary += salary[i];
            totalNewSalary += newSalary[i];
        }

        System.out.println("\nTotal Bonus Payout: " + totalBonus);
        System.out.println("Total Old Salary: " + totalOldSalary);
        System.out.println("Total New Salary: " + totalNewSalary);

        sc.close();
    }
}