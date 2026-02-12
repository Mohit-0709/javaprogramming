
import java.util.*;

public class PairSum {
    //this is for sorted array only
    public static boolean pairSum1(ArrayList<Integer> arr , int target){
        int i =0 ; 
        int j = arr.size()-1;
        while(i<j){
            int currSum = arr.get(i) + arr.get(j);
            if(currSum == target){
                return true;
            }else if(currSum>target){
                j--;
            }else{
                i++;
            }
            
        }
        return false;
    }


    //pair sum 2 -> this is for the sorted rotated array
    public static boolean pairSum2(ArrayList<Integer> arr , int target){
        int pivot = -1;
        for(int i=0 ; i<arr.size()-1 ; i++){
            if(arr.get(i)>arr.get(i+1)){
                 pivot = i;
                 break;
            }
        }
        int i= pivot+1 ; 
        int j= 0;
        while(i!=j){
            int currSum = arr.get(i) + arr.get(j);
            if(currSum==target){
                return true;
            }else if(currSum>target){
                // if(j==0){
                //     j=arr.size()-1;
                // }else{
                //     j--;
                // }
                j = (arr.size()+j-1)%arr.size();
            }else{
                // if(i==arr.size()-1){
                //     i=0;
                // }else{
                //     i++;
                // }

                i = (i+1)%arr.size();
            }
        }
        return false;
    }
    public static void main(String args[]) {
        // ArrayList<Integer> arr = new ArrayList<>();
        // arr.add(1);
        // arr.add(2);
        // arr.add(3);
        // arr.add(4);
        // arr.add(5);

        // System.out.println(pairSum1(arr , 50));


        //sorted rotated array
        ArrayList<Integer> arr = new ArrayList<>();
        arr.add(11);
        arr.add(15);
        arr.add(6);
        arr.add(8);
        arr.add(9);
        System.out.println(pairSum2(arr , 17));

    }
}
