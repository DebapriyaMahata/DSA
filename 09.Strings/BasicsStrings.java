/**
 * defineStrings
 */
import java.util.*;
public class BasicsStrings {

    public static void main(String[] args) {
        String str="abc";
        String str1=new String("abc");
        //Strings are immutable

        //Input in string
        Scanner sc=new Scanner(System.in);
        String name=sc.nextLine();//for single word .next();
        System.out.println(name);

        //LENGTH
        System.out.println(str1.length());


    }
}