public class SumOf1stNnaturalNum {
    public static int sum(int n){
         if(n==1){
            return 1;
         }
        int sumNm1=sum(n-1);
        int ans=n+sumNm1;
        return ans;
    }
    public static void main(String[] args) {
        int n=5;
        System.out.println(sum(n));
    }
}
