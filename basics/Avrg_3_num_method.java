// java method to compute the average of three numbers

import java.util.*;

public class Avrg_3_num_method {

    public static int  average(int a,int b,int c){
        return (a+b+c)/3;
    }
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       
       
       System.out.println("enter the  first number :");
       int a = sc.nextInt();
       
       System.out.println("enter the second number :");
       int b = sc.nextInt();
       
       System.out.println("enter the  third number :");
       int c = sc.nextInt();
       

       System.out.println("the average valuse is "+average(a,b,c));

       sc.close();
    }
}
