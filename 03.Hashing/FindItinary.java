import java.util.*;
public class FindItinary {
    public static String getStart( HashMap<String,String> tickits){
        HashMap<String,String> revMap=new HashMap<>();
        for (String key : tickits.keySet()) {
            revMap.put(tickits.get(key),key);
        }
        for (String key: tickits.keySet()) {
           if(!revMap.containsKey(key)){
             return key;
           }
        }
        return null;
    }
    public static void main(String[] args) {
        HashMap<String,String> tickits=new HashMap<>();
        tickits.put("Chennai","Bengaluru");
        tickits.put("Mumbai","Delhi");
        tickits.put("Goa", "Chennai");
        tickits.put("Delhi", "Goa");

        String start=getStart(tickits);
        System.out.print(start);
        for(String key:tickits.keySet()){
            System.out.print("->"+tickits.get(start));
            start=tickits.get(start);

        }
        System.out.println();

    }
}
