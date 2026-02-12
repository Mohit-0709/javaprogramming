//So basically kadanes algorithm says that if the current sum till now is negative reset it to zero
//this the most optimize solution for find the maximum subaaray sum which is O(n) 

public class kadanes {
    public static int kadannes(int arr[]){
        int currSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i = 0 ; i<arr.length ; i++){
            currSum = currSum+arr[i];
            if(currSum<0){
                currSum = 0;
            }
            if(currSum>maxSum){
                maxSum = currSum;
            }
        }
        return maxSum;
    }
    public static void main(String[] args) {
        int arr[] = { 1, -2, 6, -1, 3 };
        int ans = kadannes(arr);
        System.out.println("max sum is -> " + ans);

    }
}
