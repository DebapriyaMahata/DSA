import java.util.*;
public class PriorityQ {
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());
        pq.add(1);
        pq.add(2);
        pq.add(6);
        pq.add(4);
        pq.add(3);

        while (!pq.isEmpty()) {
            System.out.print(pq.remove() + " ");
        }
    }
}

