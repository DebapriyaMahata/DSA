import java.util.*;
public class ImpOfStackUsingDeque {
    public static class Stack{
     static Deque<Integer> deque=new ArrayDeque<>();
      public static void push(int data){
       deque.addLast(data);

      }
      public static int pop(){
        return deque.removeLast();
      }
      public static int peek(){
         return deque.peek();
      }
    }
    public static void main(String[] args) {
        Stack s=new Stack();
        s.push(1);
        s.push(2);
        s.push(3);

        System.out.println(s.pop());
        System.out.println(s.pop());
        System.out.println(s.pop());
    }
}
