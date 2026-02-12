//this is a optimal approach from brute force which only use 2 nested loop in place of three to reduce time complexity
//in this approch we are first making a prefix array which contain the sum till the index means the index contains sum of all previous elements
//and the current sum between start and end is find using formula ->currSum = prefix[end] - prefix[start-1]
//we handle the start out of bound case when start = 0 using cindition in that case -> currSum = prefix[start] only

public class maxSubArrSumPrifix {

    public static int prifixSum(int arr[]) {
        int maxSum = 0;
        int currSum = 0;
        int prefix[] = new int[arr.length];
        prefix[0] = arr[0];
        for (int i = 1; i < arr.length; i++) {
            prefix[i] = prefix[i - 1] + arr[i];
        }
        for (int i = 0; i < arr.length; i++) {
            int start = i;
            for (int j = i; j < arr.length; j++) {
                int end = j;
                currSum = start == 0 ? prefix[start] : prefix[end] - prefix[start - 1];
                if (currSum > maxSum) {
                    maxSum = currSum;
                }
            }
        }

        return maxSum;
    }

    public static void main(String[] args) {
        int arr[] = { 1, -2, 6, -1, 3 };
        int ans = prifixSum(arr);
        System.out.println("max sum is -> " + ans);

    }
}