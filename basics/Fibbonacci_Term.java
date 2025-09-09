import java.util.*;
public class Fibbonacci_Term {
    public static void main(String args[]) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter terms:");

        int x = 0,y = 1,z = 0, term = 1;
        int n = sc.nextInt();

        while(term<=n){
              System.out.println(z);
              x=y;
              y=z;
              z=x+y;
              term = term+1;
        }

        sc.close();
    }
}
