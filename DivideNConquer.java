public class DivideNConquer {
    public static void print(int[] arr){
        for(int i =0 ; i<arr.length ; i++){
            System.out.print(arr[i]+ " ");
        }
        System.out.println();
    }

    public static void mergeSort(int[] arr , int si , int ei ){
         if(si>=ei){
            return;
         }
         int mid = si + (ei-si)/2;
         mergeSort(arr, si, mid);
         mergeSort(arr, mid+1, ei);
         merge(arr , si , ei , mid);
    }
    public static void merge(int arr[] , int si , int ei , int mid){
        int temp[] = new int[ei-si+1];
        int i = si; //iterstor for left part
        int j = mid+1; //iterator for right part
        int k = 0;  //iterator for temp array

        while(i<=mid && j<=ei){
            if(arr[i]<arr[j]){
                temp[k] = arr[i];
                i++ ; 
            }else{
                temp[k] = arr[j];
                j++ ;
            }
             k++;
        }

        while(i<=mid){
            temp[k++] = arr[i++];
        }

        while(j<=ei){
            temp[k++] = arr[j++] ;
        }
       
        //copy the temp to original
        for(k=0 , i=si ; k<temp.length ; k++ ,i++){
            arr[i] = temp[k];
        }
    }

    //Quick Sort average Case nlogn worst case n^2

    public static void quickSort( int arr[] , int si , int ei){
        if(si>=ei){
            return;
        }
       int pidx = partition(arr, si , ei);
       quickSort(arr , si , pidx-1);
       quickSort(arr , pidx+1 , ei);

    }

    public static int partition(int arr[] , int si , int ei){
         int pivot = arr[ei];
         int i = si-1;
         for(int j =si ; j<ei ; j++){
            if(arr[j]<=pivot){
               i++;
               //swap
               int temp = arr[j];
               arr[j] = arr[i];
               arr[i] = temp;
            }

         }
         //swapping the pivot top its correct position
         i++;
         int temp = pivot;
         arr[ei] = arr[i];
         arr[i] = temp;

         return i;

    }

    //search in sorted and rotated array
    public static int sortedNRotated(int arr[] , int si , int ei , int target){
        if(si>ei){
            return -1;
        }
           int mid  = si+(ei-si)/2;
           if(arr[mid]==target){
            return mid;
           }

           //mid on line 1
           if(arr[si]<=arr[mid]){
              //case1
              if(arr[si]<=target && target<=arr[mid]){
                  return sortedNRotated(arr , si , mid-1 , target);
              }else { //case2
                   return sortedNRotated(arr , mid+1 , ei , target);
              }
           }else //mid on line 2
           {
               //case3
               if(arr[mid]<=target && target<=arr[ei]){
                    return sortedNRotated(arr , mid+1 , ei , target);
               }else{ //case4
                     return sortedNRotated(arr , si , mid-1 , target);
               }
           }
           
    }
    public static void main(String [] args){
        // int arr[] = {2,5,1,4,3,7,-3};
        // mergeSort(arr , 0 , arr.length-1);
       
        // quickSort(arr , 0 , arr.length-1);
        // print(arr);
        
        int arr[] = {4,5,6,7,0,1,2};
        System.out.println(sortedNRotated(arr , 0 , arr.length-1 , 6));

    }
}
