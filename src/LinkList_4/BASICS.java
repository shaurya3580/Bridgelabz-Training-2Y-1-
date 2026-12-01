package LinkList_4;
public class BASICS {
    public static class Node{
       int data;
       Node next;
       Node prev;
       public Node(int data){
           this.data=data;
       }
    }
      public static Node head;
    public static Node tail;
    public static void display(){
   for(Node t=head;t!=null;t=t.next){
       System.out.print(t.data + " -> ");


   }
        System.out.println("null");

    }
   public static void main(String[] args){
        Node a = new Node(10);
        Node b = new Node(20);
        Node c = new Node(30);
        Node d = new Node(40);
        Node e = new Node(25);
        head =a;
        a.prev = null;
        a.next = b;
        b.next = c;
        b.prev = a;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.next=null;
        display();
    }
}
