public class Factorial {
    public static int factorial(int n){
       if(n==0){
        return 1;
       }
       int factNM1= factorial(n-1);
       int fact=factNM1*n;
       return fact;   
    }
    public static void main(String[] args) {
        int n=5;
        System.out.println(factorial(n));
    }
}
