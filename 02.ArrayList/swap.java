import java.util.*;

public class swap {
    public static void swap(ArrayList<Integer> list,int idx,int idx1){
        int temp=list.get(idx);
        list.set(idx,list.get(idx1));
        list.set(idx1, temp);

    }
   public static void main(String[] args) {
    ArrayList<Integer> list=new ArrayList<>();
    list.add(1);
    list.add(2);
    list.add(3);
    list.add(4);
    list.add(5);
    int idx=1,idx1=4;
    System.out.println(list);
    System.out.println("after swap:");
    swap(list, idx, idx1);
    System.out.println(list);
   } 
}
