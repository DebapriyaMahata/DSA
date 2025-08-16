import java.util.*;
public class ItrationOnHashMap{
    public static void main(String[] args) {
       HashMap<String,Integer> map=new HashMap<>();
       map.put("india", 100);
       map.put("china",120);
       map.put("usa", 50);
       map.put("indonesia", 40);
       map.put("nepal",30);
    //System.out.println(map.entrySet());
       Set<String> keys=map.keySet();
       for (String k : keys) {
          System.out.println("key="+k+",values="+map.get(k) );
       }


    }
}
