public class PrintXtoThePowerN {
    public static int power(int x,int n){
        if(n==0){
            return 1;
        }
        int pow=power(x, n-1);
        int ans=pow*x;
        return ans;
    }
    public static void main(String[] args) {
        System.out.println(power(2, 5));
    }
}
