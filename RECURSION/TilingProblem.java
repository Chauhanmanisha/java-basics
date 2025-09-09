public class TilingProblem {

    public static int til(int n){
        if(n == 0 || n == 1){
            return 1;
        }
        // Vertical choice
        int N1 = til(n-1);

        // Horizontal choice
        int N2 = til(n-2);

        int totalWay = N1 + N2;

        return totalWay;
    }
    public static void main(String args[]){
        System.out.println(til(3));
    }
}
