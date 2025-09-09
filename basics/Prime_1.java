import java.util.*;
public class Prime_1 {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        if(n==2){
            System.out.println("number is prime:");
        }
        else{
            boolean isprime =true;

            for(int i=2;i<=n-1;i++){
                if(n%i==0){
                    isprime=false;
                }
            }
            
            if(isprime==true){
                System.out.println("number is prime:");
            }

            else{
                System.out.println("number is not prime:");
            }
        }

        sc.close();
    }
}
