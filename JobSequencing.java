import java.util.*;
public class JobSequencing {
    static class Job{
        int deadline;
        int profit;
        int id ; //0(A)...

        public Job(int i , int d , int p){
            id = i;
            profit = p;
            deadline = d;
        }

    }
    public static void main(String args[]){
        int jobInfo[][] = {{4,20} , {1,10} ,{1,40} , {1,30}};
        ArrayList<Job> jobs = new ArrayList<>();
        for(int i =0 ; i<jobInfo.length ; i++){
             jobs.add(new Job(i , jobInfo[i][0] , jobInfo[i][1]));
        }

        Collections.sort(jobs , (a,b) -> b.profit-a.profit); //descending order of profit

        int time =0 ;
        int maxProfit = 0;
        ArrayList<Job> ans = new ArrayList<>();
        for(int i =0 ; i<jobs.size() ; i++){
            if(jobs.get(i).deadline>time){
                  ans.add(jobs.get(i));
                  time++;
                  maxProfit+=jobs.get(i).profit;

            }
        }

        System.out.println(maxProfit);
        for(int i=0 ; i<ans.size() ;i++){
            System.out.print(ans.get(i).id + " ");
        }
       
    }
}
