public class SumOfN {
    public static int  SUM(int n){
        if(n == 1){
            return n;
        }

        int SUMnm1 = SUM(n-1);
        int SUMn = n + SUMnm1;

        return SUMn;

    }
    public static void main(String args[]){
        int n = 10;
        System.out.println(SUM(n));
    }
}
