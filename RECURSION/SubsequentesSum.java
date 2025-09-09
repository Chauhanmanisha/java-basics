import java.util.ArrayList;
import java.util.List;

public class SubsequentesSum{
    public static void findsum(int i , int arr[] , List<Integer>current , int targetsum , int currsum ){
        
        if(i == arr.length){
            if(currsum == targetsum){
                System.out.println(current);
            }
            return;
        }

        // include the current element in the subsequence
        current.add(arr[i]);
        currsum += arr[i];
        findsum(i+1 , arr , current , targetsum , currsum);

        //backtrack and exclude the current element 
        current.remove(current.size()-1);
        currsum -= arr[i];
        findsum(i+1 , arr , current , targetsum , currsum);

    }    
    public static void main(String[] args) {
        int arr[] = {1 , 2 , 1};
        int k = 2;
        List<Integer> current = new ArrayList<>();
        System.out.println("Subsequences with sum " + k + ":");
        findsum(0, arr, current, k, 0);
    }
}