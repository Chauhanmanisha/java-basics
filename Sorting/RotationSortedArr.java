public class RotationSortedArr {

    public static int Search(int arr[], int tar, int si, int ei){
        if(si>=ei){
            return -1;
        }

        // kaam 
        int mid = si+(ei-si)/2;

        // case found
        if(arr[mid] == tar){
            return mid;
        }

        // L1
        if(arr[si] <= mid){
            // left
            if(arr[si] < tar && tar < arr[mid]){
                return Search(arr, tar, si, mid-1);
            }
            else{        // right 
                return Search(arr, tar , mid +1, ei);
            }
        }

        // L2
       else{
               if(arr[mid] <= tar && tar <= arr[ei]){
                    return Search(arr, tar, mid+1, ei);
                }
                else{
                    return Search(arr, tar, si, mid-1);
                }
       }

    }
    public static void main(String args[]){
          int arr[] = {4,5,6,7,0,1,2};
          int tar = 0;
          int tarIdx = Search(arr,tar,0,arr.length);

          System.out.println(tarIdx);
    }
}
