import java.util.*;

public class Array_Update {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("enter size of array:");
        int size = sc.nextInt();
        
        int numbers[] = new int[size];

        //INPUT
        System.out.println("enter the input:");
        for(int i=0; i<numbers.length; i++){
            numbers[i] = sc.nextInt();
        }

        for(int i=0; i<numbers.length; i++){      //UPDATE
             numbers[i]=numbers[i]+1;
        }

        for(int i=0; i<numbers.length; i++){          //OUTPUT
            System.out.print(numbers[i] +" ");
        }
 
       sc.close();  
    }
}
