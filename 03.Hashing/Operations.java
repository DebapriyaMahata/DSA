import java .util.*;
/**
 * Operations
 */
public class Operations {

    public static void main(String[] args) {
        //create
        HashMap<String,Integer> map=new HashMap<>();

        //add -O(1)
        map.put("india", 100);
        map.put("china", 150);
        map.put("usa", 50);

       System.out.println(map);
       //get-O(1)
       int population=map.get("india");
       System.out.println(population);

       //containsKey-O(1)
       System.out.println(map.containsKey("india"));
       System.out.println(map.containsKey("england"));

       //remove-O(1)
       map.remove("china");
       System.out.println("after removing china:"+map);
       //size
       System.out.println(map.size());

       //isEmpty
       map.clear();//delete all nodes
       System.out.println(map.isEmpty());
        

    }
}