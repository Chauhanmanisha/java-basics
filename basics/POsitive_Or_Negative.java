import java.util.*;
public class POsitive_Or_Negative {
   public static void main(String args[]) {
    Scanner sc =  new Scanner (System.in);
    
    int n = sc.nextInt();

    if(n<0){
        System.out.println("Negative");
    }
    else{
        System.out.println("positive");
    }

    sc.close();

   }    
}
