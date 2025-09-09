import java.util.*;

public class Sum_Of_Digits_method {

    public static  int sumDigits(int n){
        
        int rem,sum=0;
        while(n>0){
            rem = n%10;
            sum=sum+rem;
            n=n/10;
        }
        return sum;
    }
    public static void main(String args[]) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Input an integer:");
        int digits = sc.nextInt();

        System.out.println("The sum is " + sumDigits(digits));

        sc.close();
    }
}
