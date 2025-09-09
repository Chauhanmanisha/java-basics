public class Clear_last_bit {

    public static int Clearlastbit(int n, int i){
         int bitMask = (~0)<<i;
         return n & bitMask;
    }
    public static void main(String[] args) {
        System.out.println(Clearlastbit(15,2));
    }
}
