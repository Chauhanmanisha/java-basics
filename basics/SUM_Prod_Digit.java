import java.util.*;
public class SUM_Prod_Digit {
   public static void main(String args[]) {

    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int sum =0,prod = 1 ,rem;

    while(n>0){
           rem =n%10;
        if(rem%2==0){
            sum =sum+rem;
           }
        else{   
             prod = prod*rem;
           }
           n =n/10;
    }
    System.out.println("sum ="+sum+"prod ="+prod);
        
    sc.close();
   } 
}
