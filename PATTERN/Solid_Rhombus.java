public class Solid_Rhombus{

    public static void SolidRhombus(int n){
         //outer loop
         for(int i=1;i<=n; i++){

             //space
            for(int j=1; j<=(n-i); j++){
                System.out.print(" ");
            }
            // stars -n
            for(int j=1; j<=n; j++){
                System.out.print("*");

            }
            System.out.println();
         }
    }

   public static void Hollow_Rhombus(int n){
       //outer loop
        for(int i=1; i<=n; i++){

            // spaces
            for(int j=1; j<=(n-i); j++){
                System.out.print(" ");
            }

            //  hollow rectangle stars
            for(int j=1; j<=n; j++){
                if(i==1 || i==n || j==1 ||j==n){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
    }
   public static void main(String[] args) {
       SolidRhombus(4);
    //  Hollow_Rhombus(5);
   } 
}