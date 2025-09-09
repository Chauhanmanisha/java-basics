public class BitOperations {

    public static int getIthBit(int n,int i){
        
        int bitMask = 1<<i;
        if((n & bitMask) == 0){
            return 0;
        }
        else{
            return 1;
        }
    }

    public static int SetIthBit(int n, int i){
        int bitMask = 1<<i;
        
        return n | bitMask;
    } 

    public static int ClearIthBit(int n,int i){
        int bitMask = ~(1<<i);

        return n & bitMask;
    }

  /*   public static int UpdateIthBit(int n,int i,int newbit){
        if(newbit == 0){
            return clearIthBit(n,i);
        } 
        else{
            return setIthBit(n,i);
        }
    } */
    public static void main(String[] args) {
          //  System.out.println(getIthBit(10,2));
       //  System.out.println(SetIthBit(5,3)); 
         System.out.println(ClearIthBit(10,1));
    }
}
