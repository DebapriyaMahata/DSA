//sum of all digits in a numsber
//product of all digits in a number
public class Rec_04 {
    public static int sum(int num){
        if(num==0){
            return 0;
        }
        return num%10+sum(num/10);
    }
    public static int product(int num){
        if(num%10==num){
            return num;
        }
        return num%10*product(num/10);
    }
    public static void main(String[] args) {
        int num=1321;
        System.out.println(sum(num));
        System.out.println(product(num));
    }
}
