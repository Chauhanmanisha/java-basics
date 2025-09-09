import java.util.*;

public class Sum_Of_Digit {
   public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    int ram,sum = 0;
    while(n>0){
       ram = n%10;
       sum = sum+ram;
       n = n/10;
    }
    System.out.println(sum);

    sc.close();
   } 
}
