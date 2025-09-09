import java.util.*;
public class Product_Of_Digit {
   public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    System.out.println(" Enter Number:");
    int n = sc.nextInt();
    int prod = 1,rem;

    while(n>0){
        rem= n%10;
        prod = prod*rem;
        n = n/10;
    }
    System.out.println(prod);
    sc.close();
   }
}
