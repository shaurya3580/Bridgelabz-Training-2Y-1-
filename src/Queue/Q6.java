package Queue;
import java.util.Scanner;

public class Q6 {
    int[] q = new int[50];
    int front = 0, rear = -1, size = 0;

    void enqueue(int x) {
        if (size == 50) return;
        rear = (rear + 1) % 50;
        q[rear] = x;
        size++;
    }

    int dequeue() {
        if (size == 0) return -1;
        int val = q[front];
        front = (front + 1) % 50;
        size--;
        return val;
    }

    void peek() {
        if (size > 0) System.out.println(q[front]);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Q6 cq = new Q6();
        while (true) {
            int ch = sc.nextInt();
            if (ch == 1) cq.enqueue(sc.nextInt());
            else if (ch == 2) System.out.println(cq.dequeue());
            else if (ch == 3) cq.peek();
            else break;
        }
        sc.close();
    }
}