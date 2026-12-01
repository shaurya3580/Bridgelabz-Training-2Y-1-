package LinkList_4;
import java.util.Scanner;

public class Q5 {
    static class Node {
        int roll, age;
        String name, grade;
        Node next;

        Node(int r, String n, int a, String g) {
            roll = r;
            name = n;
            age = a;
            grade = g;
        }
    }

    Node head;

    void add(int pos, int r, String n, int a, String g) {
        Node node = new Node(r, n, a, g);
        if (pos <= 1 || head == null) {
            node.next = head;
            head = node;
            return;
        }
        Node curr = head;
        for (int i = 1; i < pos - 1 && curr.next != null; i++) {
            curr = curr.next;
        }
        node.next = curr.next;
        curr.next = node;
    }

    void delete(int r) {
        if (head == null) return;
        if (head.roll == r) {
            head = head.next;
            return;
        }
        Node curr = head;
        while (curr.next != null && curr.next.roll != r) {
            curr = curr.next;
        }
        if (curr.next != null) {
            curr.next = curr.next.next;
        }
    }

    Node find(int r) {
        Node curr = head;
        while (curr != null) {
            if (curr.roll == r) return curr;
            curr = curr.next;
        }
        return null;
    }

    void display() {
        Node curr = head;
        while (curr != null) {
            System.out.println(curr.roll + " " + curr.name + " " + curr.age + " " + curr.grade);
            curr = curr.next;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Q5 list = new Q5();
        while (true) {
            int ch = sc.nextInt();
            if (ch == 1) list.add(1, sc.nextInt(), sc.next(), sc.nextInt(), sc.next());
            else if (ch == 2) list.add(999, sc.nextInt(), sc.next(), sc.nextInt(), sc.next());
            else if (ch == 3) list.add(sc.nextInt(), sc.nextInt(), sc.next(), sc.nextInt(), sc.next());
            else if (ch == 4) list.delete(sc.nextInt());
            else if (ch == 5) {
                Node s = list.find(sc.nextInt());
                if (s != null) System.out.println(s.roll + " " + s.name + " " + s.age + " " + s.grade);
            } else if (ch == 6) {
                Node s = list.find(sc.nextInt());
                String g = sc.next();
                if (s != null) s.grade = g;
            } else if (ch == 7) list.display();
            else break;
        }
        sc.close();
    }
}
