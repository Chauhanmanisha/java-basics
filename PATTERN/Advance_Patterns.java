public class Advance_Patterns {
    
    public static void Hollow_pattern(int totRows,int totCols){
      //outer loop
      for(int i=1;i<=totRows;i++){
          //inner loop
          for(int j=1;j<=totCols;j++){
                 if(i==1 || i==totRows || j==1 || j==totCols){
                    System.out.print("*");
                 }
                 else{
                    System.out.print(" ");
                 }
          }
          System.out.println();
        }  
    
    }


    public static void Inverted_And_Rotated_Half_Pattern(int n){
        //outer loop
        for(int i =1;i<=n;i++){

            //space
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }

            //stars
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    

    public static void Inverted_Half_Pattern_With_Number(int n){
         //outer loop
         for(int i=1;i<=n;i++){   // (int i=n;i>=1;i--)
             //
             for(int j=1;j<=n-i+1;j++){  //(int j=1;j=i;j++)
                System.out.print(j);
             }
             System.out.println();
         }

    }


    public static void Floyds_Triangle(int n){
           int count=1;
         // outer loop
         for(int i=1;i<=n;i++){
               //for printed count
              for(int j=1;j<=i;j++){
                  System.out.print(count);
                  count++;
              }
              System.out.println();
         }
    }


    public static void Zero_Triangle(int n){
         // outer loop
         for(int i=0;i<n;i++){
            
            for(int j=0;j<=i;j++){ // EVEN
                
                if((i+j)%2==0){
                    System.out.print("1");
                }
                else{
                    System.out.print("0");
                }
            }

            System.out.println();
         }
    }

    
    public static void main(String[] args) {
       //  Hollow_pattern(4,4);
       //  Inverted_And_Rotated_Half_Pattern(4);
      // Inverted_Half_Pattern_With_Number(5);
     //  Floyds_Triangle(5);
        Zero_Triangle(5);
      
    }
}
