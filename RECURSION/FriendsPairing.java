public class FriendsPairing {

    public static int Friends(int n){
        if(n == 1 || n == 2){
            return n;
        }
       
        // single
        int N1 = Friends(n-1);
        
        //pairing
        int N2 = Friends(n-2); 
        int pairingWay = n-1 * N2;

        // totalWays 
        int totalWays = N1 + pairingWay;

        return totalWays;
    }
    public static void main(String args[]){
         System.out.println(Friends(3));
    }
}