//you are given n activitites with start and end time .Select the max number of activities  
//that can be performed by a single person , assuming that person can only work a single 
//activity at a time . 
import java.util.*;
public class ActivitySelection {
    public static void main(String args[]){

        //1->assuming the endings are already sorted
        int [] start = {1,3,0,5,8,5};
        int [] end = {2,4,6,7,9,9};

        //taking A0 activity as first activity as the end time is sorted so it si minimum
        // int endTime = end[0];
        // int maxAct = 1;
        // ArrayList<Integer> ans = new ArrayList<>();
        // ans.add(0);
        // for(int i=1 ; i<start.length ;i++){
        //     if(start[i]>endTime){
        //         ans.add(i);
        //         maxAct++;
        //         endTime = end[i];
        //     }
        // }

        // System.out.println("maximum activities : "+ maxAct);
        // System.out.print(ans);


        //2->the end times are not in sorted order so we have to sort it maually
        
        int [][] activities = new int[start.length][3];
        for(int i =0 ; i<start.length;i++){
            activities[i][0] = i;
            activities[i][1] = start[i];
            activities[i][2] = end[i];
        }

        Arrays.sort(activities , Comparator.comparingDouble(o -> o[2]));

        int endTime = activities[0][0];
        int maxAct = 1;
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(activities[0][0]);
        for(int i = 1 ; i<start.length ; i++){
            if(activities[i][1]>endTime){
                ans.add(activities[i][0]);
                maxAct++;
                endTime = activities[i][2];
            }
        }
         System.out.println("maximum activities : "+ maxAct);
        System.out.print(ans);




    }
}
