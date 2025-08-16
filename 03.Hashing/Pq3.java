import java.util.*;
public class Pq3 {

    public static void main(String[] args) {
        String str="tree";
        HashMap<Character,Integer> map=new HashMap<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

    }
}
