import java.util.*;
public class IndianCoin {
    public static void main(String[] args) {
        Integer coins[]={1,2,5,10,20,50,100,500,2000};
        int amount=590;

       Arrays.sort(coins,Comparator.reverseOrder());
        int num=0;
        for(int i=0;i<coins.length;i++){
            if(coins[i]<=amount){
                while(coins[i]<=amount){
                    num++;
                    amount-=coins[i];
                }
            }
        }
        System.out.println(num);
    }
}
