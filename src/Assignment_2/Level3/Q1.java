package Assignment_2.Level3;
import java.util.Scanner;

public class Q1 {
    public static String[] getBmiAndStatus(double weightKg, double heightCm) {
        double heightM = heightCm / 100.0;
        double bmi = weightKg / (heightM * heightM);
        String status;

        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi < 25.0) {
            status = "Normal";
        } else if (bmi < 30.0) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        return new String[]{
                String.format("%.2f", bmi),
                status
        };
    }

    public static String[][] computeBmiTable(double[][] hwData) {
        String[][] result = new String[hwData.length][4];

        for (int i = 0; i < hwData.length; i++) {
            double weight = hwData[i][0];
            double height = hwData[i][1];
            String[] bmiInfo = getBmiAndStatus(weight, height);

            result[i][0] = String.format("%.2f", height);
            result[i][1] = String.format("%.2f", weight);
            result[i][2] = bmiInfo[0];
            result[i][3] = bmiInfo[1];
        }

        return result;
    }

    public static void displayTable(String[][] table) {
        System.out.println("\nPerson\tHeight(cm)\tWeight(kg)\tBMI\t\tStatus");
        for (int i = 0; i < table.length; i++) {
            System.out.println((i + 1) + "\t" + table[i][0] + "\t\t" + table[i][1] + "\t\t" + table[i][2] + "\t\t" + table[i][3]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] hwData = new double[10][2];

        for (int i = 0; i < 10; i++) {
            System.out.println("Enter weight (kg) and height (cm) for person " + (i + 1) + ":");
            hwData[i][0] = sc.nextDouble();
            hwData[i][1] = sc.nextDouble();
        }

        String[][] bmiTable = computeBmiTable(hwData);
        displayTable(bmiTable);
        sc.close();
    }
}