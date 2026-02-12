//It's a hard level problem on leetcode in this we are following the below steps
//1) make leftMax auxilary array which conatain the left maximum boundary
//2) make rightMax auxilary arraywhich contain the right maximum bouundary
//3) run a loop in which find waterlevel = min(left[i] , right[i]);
//4) find trappedWater += waterLevel-height[i];
//5) give condition for if trapped is negative reset it to 0

public class trappWater {
    public static int trap(int[] height) {
        int left[]=new int [height.length];
        int right[]=new int [height.length];
        int trapped = 0;
        left[0]=height[0];
        right[height.length-1] = height[height.length-1];
        int leftMax = height[0];
        int rightMax = height[height.length-1];
        for(int i = 1 ; i<height.length ; i++){
              if(height[i]<leftMax){
                left[i] = leftMax;
              }else{
                leftMax = height[i];
                left[i]=leftMax;
              }
        }
        for(int i = height.length-2 ; i>=0 ; i--){
            if(height[i]<rightMax){
                right[i]=rightMax;
            }else{
                rightMax=height[i];
                right[i]=rightMax;            }
        }

        for(int i = 0 ; i<height.length ;  i++){
            int waterlevel = Math.min(left[i],right[i]);
            trapped = waterlevel-height[i]<0?trapped+0:trapped+(waterlevel-height[i]);
        }
        return trapped;
    }

    public static void main(String args[]){
        int arr[] = {4,2,0,3,2,5};
        System.out.println(trap(arr));
    }
}
