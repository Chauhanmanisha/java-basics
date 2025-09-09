public class PrintDec{

    public static void DEC(int n){
        if(n == 1){
            System.out.print(n);
            return;
        }

        System.out.print(n+" ");
        
        DEC(n-1);
    }

    public static void INC(int n){
        if(n == 1){
            System.out.print(n+" ");
            return;
        }

        INC(n-1);
        System.out.print(n+" ");
    }
    public static void main(String[] args) {
        int n = 10;
        //DEC(n);
        INC(n);
    }
}