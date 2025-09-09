public class PrintPower {

    public static int Pow(int x , int n){
        if( n == 0){
            return 1;
        }
      //  int xnm1 = Pow(x, n-1);
     //   int xn = x * xnm1;
        
        return x * Pow(x, n-1);
    } 

    // optimized

    public static int OptimizedPow(int x , int n){

        if(n == 0){
            return 1;
        }

        int halfPower = OptimizedPow(x , n/2);
        int halfPowerSqr = halfPower * halfPower;

        if(n%2 != 0){
            halfPowerSqr = x * halfPowerSqr;
        }

        return halfPowerSqr;
    }

    public static void main(String args[]){
        System.out.println(OptimizedPow(2,10));
    }
}
