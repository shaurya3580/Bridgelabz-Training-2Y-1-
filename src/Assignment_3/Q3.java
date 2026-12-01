package Assignment_3;
import java.util.Scanner;

public class Q3 {
    public static boolean solveFirst(int row, int n, int[] queens, boolean[] cols,
                                     boolean[] d1, boolean[] d2, boolean[][] forbidden) {
        if (row == n) {
            return true;
        }

        for (int col = 0; col < n; col++) {
            if (forbidden[row][col]) {
                continue;
            }
            int idx1 = row - col + (n - 1);
            int idx2 = row + col;

            if (!cols[col] && !d1[idx1] && !d2[idx2]) {
                queens[row] = col;
                cols[col] = true;
                d1[idx1] = true;
                d2[idx2] = true;

                if (solveFirst(row + 1, n, queens, cols, d1, d2, forbidden)) {
                    return true;
                }

                queens[row] = -1;
                cols[col] = false;
                d1[idx1] = false;
                d2[idx2] = false;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        System.out.print("Enter number of forbidden squares: ");
        int fCount = sc.nextInt();
        boolean[][] forbidden = new boolean[n][n];

        for (int i = 0; i < fCount; i++) {
            System.out.print("Enter row and col: ");
            int r = sc.nextInt();
            int c = sc.nextInt();
            if (r >= 0 && r < n && c >= 0 && c < n) {
                forbidden[r][c] = true;
            }
        }

        int[] queens = new int[n];
        for (int i = 0; i < n; i++) {
            queens[i] = -1;
        }

        boolean[] cols = new boolean[n];
        boolean[] d1 = new boolean[2 * n - 1];
        boolean[] d2 = new boolean[2 * n - 1];

        if (solveFirst(0, n, queens, cols, d1, d2, forbidden)) {
            for (int r = 0; r < n; r++) {
                System.out.println("Row " + r + " -> Col " + queens[r]);
            }
        } else {
            System.out.println("No solution");
        }

        sc.close();
    }
}