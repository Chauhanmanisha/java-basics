import java.util.*;
public class Palindrome {
   public static void main(String[] args) {
     
      Scanner sc = new Scanner(System.in);
      int n = sc.nextInt();
      int rem,rev=0;
      int z=n;
      while(n>0){
         rem =n%10;
         rev = rev*10+rem;
         n = n/10;
      }
      if(rev==z){
            System.out.println("Palindrome");
         }
      else{
            System.out.println("Not Palindrome");
         
      }
      sc.close();
   } 
}
