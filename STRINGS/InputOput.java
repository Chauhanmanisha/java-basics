import java.util.*;
public class InputOput {
     public static void main(String[] args) {
        
      /*   String str = "abc";
        String str1 = "xyz";

        String str2 = new String("xyz");
        
        System.out.println(str);
        System.out.println(str1);
        System.out.println(str2);*/

        Scanner sc = new Scanner (System.in);

        String name;
     //   name = sc.next();  // only single word
          
          name = sc.nextLine();   // takes complete line with space

        System.out.println(name);
        
        sc.close();
        
     }
}
