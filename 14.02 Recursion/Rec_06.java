//count the number of zeroes in a digit
public class Rec_06 {
    public static int count(int n,int c){
        if(n%10==n)return c;
         if(n%10==0){
            return count(n/10, c+1);
         }
         return count(n/10, c);
    }
    public static void main(String[] args) {
        int digit=350023900;
        System.out.println(count(digit, 0));
    }
}
