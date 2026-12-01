package LinkList_4;
import java.util.Scanner;

public class Q6 {
    static class Node {
        String title, director;
        int year;
        double rating;
        Node next, prev;

        Node(String t, String d, int y, double r) {
            title = t;
            director = d;
            year = y;
            rating = r;
        }
    }

    Node head, tail;

    void add(int pos, String t, String d, int y, double r) {
        Node node = new Node(t, d, y, r);
        if (head == null) {
            head = tail = node;
            return;
        }
        if (pos <= 1) {
            node.next = head;
            head.prev = node;
            head = node;
            return;
        }
        Node curr = head;
        for (int i = 1; i < pos - 1 && curr.next != null; i++) {
            curr = curr.next;
        }
        if (curr.next == null) {
            tail.next = node;
            node.prev = tail;
            tail = node;
            return;
        }
        node.next = curr.next;
        node.prev = curr;
        curr.next.prev = node;
        curr.next = node;
    }

    void delete(String t) {
        Node curr = head;
        while (curr != null && !curr.title.equals(t)) {
            curr = curr.next;
        }
        if (curr == null) return;
        if (curr.prev != null) curr.prev.next = curr.next;
        else head = curr.next;
        if (curr.next != null) curr.next.prev = curr.prev;
        else tail = curr.prev;
    }

    void search(String key) {
        Node curr = head;
        while (curr != null) {
            if (curr.director.equals(key) || String.valueOf(curr.rating).equals(key)) {
                System.out.println(curr.title + " " + curr.director + " " + curr.year + " " + curr.rating);
            }
            curr = curr.next;
        }
    }

    void updateRating(String t, double r) {
        Node curr = head;
        while (curr != null) {
            if (curr.title.equals(t)) {
                curr.rating = r;
                return;
            }
            curr = curr.next;
        }
    }

    void display(boolean reverse) {
        Node curr = reverse ? tail : head;
        while (curr != null) {
            System.out.println(curr.title + " " + curr.director + " " + curr.year + " " + curr.rating);
            curr = reverse ? curr.prev : curr.next;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Q6 list = new Q6();
        while (true) {
            int ch = sc.nextInt();
            if (ch == 1) list.add(1, sc.next(), sc.next(), sc.nextInt(), sc.nextDouble());
            else if (ch == 2) list.add(999, sc.next(), sc.next(), sc.nextInt(), sc.nextDouble());
            else if (ch == 3) list.add(sc.nextInt(), sc.next(), sc.next(), sc.nextInt(), sc.nextDouble());
            else if (ch == 4) list.delete(sc.next());
            else if (ch == 5) list.search(sc.next());
            else if (ch == 6) list.display(false);
            else if (ch == 7) list.display(true);
            else if (ch == 8) list.updateRating(sc.next(), sc.nextDouble());
            else break;
        }
        sc.close();
    }
}