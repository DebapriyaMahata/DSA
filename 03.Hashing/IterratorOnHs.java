import java.util.*;

public class IterratorOnHs {
   public static void main(String[] args) {
    HashSet<String> cities =new HashSet<>();
    cities.add("kolkata");
    cities.add("bengalor");
    cities.add("delhi");
    cities.add("mumbai");

  /*   Iterator it=cities.iterator();
    while (it.hasNext()) {
        System.out.println(it.next());
    }
   */
  for (String city : cities) {
    System.out.println(city);
  }
   }
}
