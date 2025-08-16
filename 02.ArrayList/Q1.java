import java.util.*;
public class Q1 {
    public static boolean montonicAl( ArrayList<Integer> nums){
        boolean inc=true;
        boolean dec=true;
        
        for(int i=0;i<nums.size()-1;i++){
            if(nums.get(i)>nums.get(i+1)){
                inc= false;
            }
            if(nums.get(i)<nums.get(i+1)){
                dec=false;
            }
        }
        return inc||dec;

    }
    public static void main(String[] args) {
        ArrayList<Integer> nums=new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.add(2);
        nums.add(1);
        System.out.println(montonicAl(nums));
        boolean a=true || false;
        System.out.println(a);
    }
}
