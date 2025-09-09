public class sorted_matrix_search{

    public static boolean StaircaseSearch(int matrix[][],int key){
        int Row = 0 , Col = matrix[0].length-1;

        while(Row < matrix.length && Col >= 0){

            if(matrix[Row][Col] == key){
                System.out.println("Found key at"+ "(" + Row + "," + Col +")");

                return true;
            }
            else if(key < matrix[Row][Col]){
                Col--;
            }
            else if(key > matrix[Row][Col]){
                Row++;
            }

        }

        System.out.println(" key not found");

        return false;
    }

   public static void main(String[] args) {
     int matrix[][] ={ {10,20,30,40} , {15,25,35,45} , {27,29,37,48} , {32,33,39,50}};
     
     int key = 33;

     StaircaseSearch(matrix,key);
    
    }
}