public class MaxSubarraySUM{

    public static void maxSubarraySum(int numbers[]){
        int currSum=0;
        int MaxSum = Integer.MIN_VALUE;

        for(int i=0; i<numbers.length; i++){
            int start = i;

            for(int j=i; j<numbers.length; j++){
                int end = j;
                   currSum=0; 

                 for(int k=start; k<=end; k++){
                    //subarray sum
                    currSum += numbers[k];
                 }
                 System.out.println(currSum);
                 if(MaxSum < currSum){
                    MaxSum=currSum;
                 }
            }
            System.out.println();
        }

        System.out.println("MaxSum = "+ MaxSum);

    }
    public static void main(String args[]) {
        int numbers[]={1,-2,6,-1,3};
        maxSubarraySum(numbers);
    }
}