public class Occurence {
    
    public static int  First(int arr[],int key,int i){

        if(i == arr.length){
            return -1;
        }

        if(arr[i] == key){
            return i;
        }

       return  First(arr , key , i+1);

    }


    // last occurence

    public static int Last(int arr[] , int key , int i){

        if(i == arr.length){
            return -1;
        }

       int isFound = Last(arr , key , i+1);

       if(isFound != -1){
            return isFound;
       }

       if(arr[i] == key){
           return i;
       }

     /*  if(isFound == -1 && arr[i] == key){
            return i;
       } */

       return isFound;
    }

    // All occurence

    public static void AllOccu(int arr[] , int key , int i){
        if(i == arr.length){
            return;
        }

        if(arr[i] == key){
            System.out.print(i+" ");
        }

        AllOccu(arr,key,i+1);
    }
    public static void main(String args[]){
        int arr[] = {1,2,3,4,4,5,6,7,6,8,9,1};

     //   System.out.println(First(arr,4,0));

     AllOccu(arr,4,0);
     System.out.println();

    }
}
