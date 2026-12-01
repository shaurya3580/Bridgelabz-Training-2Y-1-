package LinkList_4;

public class Linked_List {
    static class Node {
        int data;
        Node next;

        public Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class LinkedList {
        Node head;

        public void insert(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
                return;
            }
            Node temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = newNode;
        }

        public void traverseList() {
            if (head == null) {
                System.out.println("The list is empty.");
                return;
            }

            Node curr = head;
            System.out.print("Linked List: ");
            while (curr != null) {
                System.out.print(curr.data);
                if (curr.next != null) {
                    System.out.print(" -> ");
                }
                curr = curr.next;
            }
            System.out.println();
        }
    }

    public class Main {
        public static void main(String[] args) {
            LinkedList list = new LinkedList();
            list.insert(10);
            list.insert(20);
            list.insert(30);
            list.insert(40);

            list.traverseList();
        }
    }


}
