import java.util.*;

public class Palindrome_method {
     
    public static boolean  isPalindrome(int n){ 
    
           int rem,rev=0;
          int z=n;
        while(n>0){
             rem =n%10;
             rev = rev*10+rem;
             n = n/10;
        }
        
        if(z==rev){
            return true;
        }
        else{
            return false;
        }
    
}
    public static void main(String args[]) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number to check:");
        int n=sc.nextInt();
        
        if(isPalindrome(n)){
            System.out.println("number :"+ n +"is a palindrome");
        }
        else{
            System.out.println("number"+ n +"is not palindrome");
        }

        sc.close();
    }
}
