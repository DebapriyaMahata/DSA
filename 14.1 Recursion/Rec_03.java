public class Rec_03 {
    public static int factorial(int n){
        if(n<=1){
            return n;
        }
        return n*factorial(n-1);
    }
    public static int nthSum(int n){
        if(n==1){
            return 1;
        }
        return n+nthSum(n-1);
    }
    public static void main(String[] args) {
        int n=5;
        System.out.println(factorial(n));
        System.out.println(nthSum(n));
    }
}
