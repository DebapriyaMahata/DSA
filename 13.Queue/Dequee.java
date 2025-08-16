import java.util.*;
public class Dequee {
    public static void main(String[] args) {
        Deque<Integer> deque=new ArrayDeque<>();
        deque.addFirst(2);
        deque.addFirst(1);
        deque.addLast(3);
        deque.addLast(4);
        deque.removeLast();
        System.out.println(deque);
        System.out.println(deque.getFirst()+" "+deque.getLast());
    }
}
