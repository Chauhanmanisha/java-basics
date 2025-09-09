import java.util.*;
public class Armstrong_Number {
   public static void main(String[] args) {
    
        Scanner sc = new Scanner (System.in);
        int n = sc.nextInt();
    
        int rem ,cube ,sum =0;
        int z=n;

        while(n>0){
         rem = n%10;
         cube = rem*rem*rem;
        sum = sum+cube;
         n=n/10;
        }
       if(sum==z){
           System.out.println("Armstrong");
       }
       else{
           System.out.println("Not Armstrong");
        } 

        sc.close();
    }

}
