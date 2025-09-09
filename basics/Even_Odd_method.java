import java.util.*;

public class Even_Odd_method {

    public static  boolean isEven(int n){
          if(n%2==0){
            return true;
          }
          else{
            return false;
          }
          
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("enter the number:");
        int n=sc.nextInt();
        
        if(isEven(n)){
            System.out.println("Number is even");
        }
        else{
            System.out.println("Number is odd");
        }

        sc.close();
    }
}
