public class Fibonacci{
    public static int fibo(int n){
        if(n == 0 || n == 1){
            return n;
        }

        int N1 = fibo(n-1);
        int N2 = fibo(n-2);

        return N1+N2;

    }
    public static void main(String args[]){
        int n = 5;
        System.out.println(fibo(n));
    }
}