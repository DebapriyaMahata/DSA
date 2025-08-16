//reverse a number
public class Rec_05 {
    static int sum=0;
    public static void reverse(int num){
        if(num==0){
            return;
        }
        int rem=num%10;
        sum=(sum*10)+rem;
         reverse(num/10);
    }

    //palindrome or not
    public static boolean isPalindrome(int num){
        return num== sum;
    }
    public static void main(String[] args) {
        int num=25689;
        reverse(num);
        System.out.println(sum);
        
    }
}
