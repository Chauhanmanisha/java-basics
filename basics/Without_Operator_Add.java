import java.util.*;

public class Without_Operator_Add {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a and b:");

        int a = sc.nextInt();
        int b = sc.nextInt();

        while(b>0){
            a++;
            b--;
        }
        System.out.println(a);
       
        sc.close();
 
    }
}
