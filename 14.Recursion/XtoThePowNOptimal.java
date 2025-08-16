public class XtoThePowNOptimal {
    public static int power(int x,int n){
        if(n==0){
            return 1;
        }
        int halfPow=power(x, n/2);
        int halfPowSqu=halfPow*halfPow;
        if(n%2!=0){
            halfPowSqu=halfPowSqu*x;
        }
        return halfPowSqu;
    }
    public static void main(String[] args) {
        int x=2;
        int n=5;
        System.out.println(power(2, 5));
    }
}
