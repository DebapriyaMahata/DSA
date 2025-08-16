import java.util.*;
public class ImpOfStackUsingList {
   public static class Stack{
      static ArrayList<Integer> list=new ArrayList<>();
      //isEmpty Function
      public static boolean isEmpty(){
         return list.size()==0;
      }
      //push function
      public static void push(int data){
        
           list.add(data);
      }
      //pop function
      public static int pop(){
         if(list.isEmpty()){
            return -1;
         }
         int val=list.get(list.size()-1);
         list.remove(list.size()-1);
         return val;
      }
      public static int peek(){
         return list.get(list.size()-1);
      }
   }
   public static void main(String[] args) {
    Stack s=new Stack();
    s.push(0);
    s.push(1);
    s.push(2);
    s.push(3);
    while(!s.isEmpty()){
    System.out.println(s.peek());
    s.pop();
    }
   } 
}