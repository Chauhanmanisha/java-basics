public class Sum_os_row {
    
    public static void main(String[] args) {
        
        int nums[][] = {{1,4,9},{11,4,3},{2,2,3}};
        int sum=0;

           for(int j=0; j<nums[0].length; j++){
            // sum of 2nd row
            sum =sum+nums[1][j];
           }  
       System.out.println(sum);
    }
}
