package Assignment_3;
import java.util.Scanner;

public class Q1 {
    static int[][] children = {
            {1, 2, 4},
            {5, 6},
            {7, 3},
            {8},
            {},
            {},
            {},
            {},
            {}
    };
    static int[] nodeSize = {0, 0, 0, 0, 20, 100, 50, 10, 200};
    static boolean[] isFile = {false, false, false, false, true, true, true, true, true};

    public static int calcRecursive(int node, boolean[] visited) {
        if (visited[node]) {
            return 0;
        }
        visited[node] = true;

        if (isFile[node]) {
            return nodeSize[node];
        }

        int sum = 0;
        for (int i = 0; i < children[node].length; i++) {
            sum += calcRecursive(children[node][i], visited);
        }
        return sum;
    }

    public static int calcIterative(int root) {
        int[] stack = new int[50];
        int top = -1;
        boolean[] visited = new boolean[nodeSize.length];
        int sum = 0;

        top++;
        stack[top] = root;
        visited[root] = true;

        while (top >= 0) {
            int curr = stack[top];
            top--;

            if (isFile[curr]) {
                sum += nodeSize[curr];
            } else {
                for (int i = 0; i < children[curr].length; i++) {
                    int next = children[curr][i];
                    if (!visited[next]) {
                        visited[next] = true;
                        top++;
                        stack[top] = next;
                    }
                }
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter root node index: ");
        int root = sc.nextInt();

        System.out.println("Recursive Size: " + calcRecursive(root, new boolean[nodeSize.length]));
        System.out.println("Iterative Size: " + calcIterative(root));
        sc.close();
    }
}