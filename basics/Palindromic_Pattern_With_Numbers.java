public class Palindromic_Pattern_With_Numbers {

    public static void pattern(int n){

        // outer loop
        for(int i=1; i<=n; i++){

        // spaces
        for(int j=1; j<=n-i; j++){
             System.out.print(" ");
        }
        
        // decsending
        for(int j=i; j>=1; j--){
            System.out.print(j);
        }

        // ascendingint 
        for(int j=2; j<=i; j++){
            System.out.print(j);
        }
        System.out.println();
    }
}
    public static void main(String[] args) {
        pattern(5);
    }
}
