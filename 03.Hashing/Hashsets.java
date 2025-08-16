import java.util.*;
public class Hashsets {
    public static void main(String[] args) {
        //No duplicates in HashSets(unique values)
        HashSet<Integer> hs=new HashSet<>();
        hs.add(1);
        hs.add(2);
        hs.add(3);
        hs.add(1);
        hs.add(2);
        hs.remove(1);
        hs.clear();
        System.out.println(hs);
        
        
        System.out.println(hs.size());
        System.out.println(hs.isEmpty());
       



        
        if(hs.contains(1)){
            System.out.println("set contains 1");
        }
       /*  if(hs.contains(5)){
            System.out.println("set contains 5");
        }*/

    }
}
