import java.util.Deque;
import java.util.LinkedList;

public class DequeExample {
    public static void main(String args[]){
        Deque<Integer> deque = new LinkedList<>();
        deque.addFirst(1);
        deque.addFirst(3);
        deque.addLast(2);
        System.out.println(deque);
        deque.removeFirst();
        deque.removeLast();
        System.out.println(deque);
        deque.addLast(4);
        System.out.println(deque.getFirst());
        System.out.println(deque.getLast());

    }
}
