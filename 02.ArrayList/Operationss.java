import java.util.*;
public class Operationss {
    public static void main(String[] args) {
      ArrayList<Integer> list=new ArrayList<>();
      //add element-O(1)
      list.add(1);
      list.add(2);
      list.add(3);
      list.add(4);
      list.add(5);
      list.add(1,9);
      System.out.println(list);
      
      //get element-O(1)
      int element=list.get(0);
      System.out.println(element);

      //remove element-O(n)
      list.remove(4);
      System.out.println(list);

      //set element-O(n)
      list.set(2,10);
      System.out.println(list);

      //contains element-O(n)
      System.out.println(list.contains(0));
      System.out.println(list.contains(1));


    }
}
