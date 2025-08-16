import java.util.*;

public class Sorting {
  public static void main(String[] args) {
    ArrayList<Integer> list=new ArrayList<>();
    list.add(2);
    list.add(1);
    list.add(4);
    list.add(3);
    list.add(5);
    System.out.println(list);
   Collections.sort(list);
   System.out.println("after sorting->"+list);
   //descending order
   Collections.sort(list,Collections.reverseOrder());
   System.out.println(list);
  }  
}
