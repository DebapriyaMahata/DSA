import java.util.*;
public class ImpOfQueueUsingDeque {
    public static class Queue{
        static Deque<Integer> deque=new ArrayDeque<>();
         public static void add(int data){
          deque.addLast(data);
   
         }
         public static int remove(){
           return deque.removeFirst();
         }
         public static int peek(){
            return deque.peek();
         }
       }
    public static void main(String[] args) {
        Queue q=new Queue();
        q.add(0);
        q.add(2);
        q.add(3);
        System.out.println(q.remove());
        System.out.println(q.remove());
        System.out.println(q.remove());

    }
}
