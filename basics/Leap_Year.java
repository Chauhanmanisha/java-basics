import java.util.*;

public class Leap_Year {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("ENTER YEAR:");
        
        int year = sc.nextInt();
        
        if(year % 400 ==0 && year % 100 ==0){
            System.out.println("LEAP YEAR");
        }
        else if(year % 4==0 && year %100 !=0){
            System.out.println("LEAP YEAR");
        }
        else{
            System.out.println("NOT LEAP YEAR");
        }

        sc.close();
    }
}
