public class OddEven {
    
    public static void oddeven(int n){
        int bitMask = 1;
        if((n & bitMask) == 0){
            //even 
            System.out.println("even number");
        }
        else{
              System.out.println(" odd number");
        }  
    }
   public static void main(String[] args){  
       oddeven(5);
   }
}
