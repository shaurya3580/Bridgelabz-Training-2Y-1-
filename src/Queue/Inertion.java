package Queue;
import java.util.LinkedList;
import java.util.Queue;

public class Inertion {
    public static void main(String[] args) {
        int[] elements = {20, 40, 60, 80};
        Queue<Integer> queue = new LinkedList<>();

        for (int element : elements) {
            queue.add(element);
        }

        System.out.println("Initial Queue: " + queue);

        int frontElement = queue.peek();
        System.out.println("Front Element (Peek): " + frontElement);

        int removedElement = queue.poll();
        System.out.println("Removed Element: " + removedElement);
        System.out.println("Queue after removal: " + queue);

        queue.add(100);
        System.out.println("Queue after adding 100: " + queue);

        System.out.println("Contains 60? " + queue.contains(60));
        System.out.println("Queue Size: " + queue.size());
        System.out.println("Is Queue Empty? " + queue.isEmpty());

        queue.clear();
        System.out.println("Queue after clear: " + queue);
    }
}