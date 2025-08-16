public class PrintNthFibonacci {
    public static int nthFibonacci(int n){
        if(n==0 || n==1){
            return n;
        }
        int nM1=nthFibonacci(n-1);
        int nM2=nthFibonacci(n-2);
        int fib=nM1+nM2;
        return fib;
    }
    public static void main(String[] args) {
        int n=5;
        System.out.println(nthFibonacci(n));
    }
}
