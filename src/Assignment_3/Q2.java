package Assignment_3;
import java.util.Scanner;

public class Q2 {
    static int[] dr = {-1, -1, -1, 0, 0, 1, 1, 1};
    static int[] dc = {-1, 0, 1, -1, 1, -1, 0, 1};
    static int pathCount = 0;

    public static boolean dfsFirst(char[][] grid, String word, int r, int c, int idx, boolean[][] visited) {
        if (idx == word.length() - 1) {
            return true;
        }

        visited[r][c] = true;
        for (int d = 0; d < 8; d++) {
            int nr = r + dr[d];
            int nc = c + dc[d];
            if (nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length
                    && !visited[nr][nc] && grid[nr][nc] == word.charAt(idx + 1)) {
                if (dfsFirst(grid, word, nr, nc, idx + 1, visited)) {
                    visited[r][c] = false;
                    return true;
                }
            }
        }
        visited[r][c] = false;
        return false;
    }

    public static void dfsAll(char[][] grid, String word, int r, int c, int idx, boolean[][] visited, String path) {
        if (idx == word.length() - 1) {
            pathCount++;
            System.out.println("Path " + pathCount + ": " + path);
            return;
        }

        visited[r][c] = true;
        for (int d = 0; d < 8; d++) {
            int nr = r + dr[d];
            int nc = c + dc[d];
            if (nr >= 0 && nr < grid.length && nc >= 0 && nc < grid[0].length
                    && !visited[nr][nc] && grid[nr][nc] == word.charAt(idx + 1)) {
                dfsAll(grid, word, nr, nc, idx + 1, visited, path + " -> (" + nr + "," + nc + ")");
            }
        }
        visited[r][c] = false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[][] grid = {
                {'C', 'A', 'T', 'S'},
                {'O', 'R', 'E', 'A'},
                {'D', 'E', 'A', 'M'},
                {'E', 'L', 'L', 'S'}
        };

        System.out.print("Enter target word: ");
        String target = sc.next();

        boolean found = false;
        boolean[][] visited = new boolean[4][4];
        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (grid[r][c] == target.charAt(0) && dfsFirst(grid, target, r, c, 0, visited)) {
                    found = true;
                }
            }
        }
        System.out.println("Word Found: " + found);

        for (int r = 0; r < 4; r++) {
            for (int c = 0; c < 4; c++) {
                if (grid[r][c] == target.charAt(0)) {
                    dfsAll(grid, target, r, c, 0, visited, "(" + r + "," + c + ")");
                }
            }
        }
        System.out.println("Total Ways: " + pathCount);
        sc.close();
    }
}