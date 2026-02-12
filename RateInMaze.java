public class RateInMaze {
    public static void solution(int maze[][] , int i , int j , int n , int[][] ans){
           if(i<0 ||  i>=n || j<0 || j>=n || maze[i][j]==0 || maze[i][j]==-1){
               
               return;
           }
            maze[i][j]=-1;
            ans[i][j]=1;
           solution(maze , i+1 , j , n , ans );
           
           solution(maze , i , j+1 , n , ans);
           
           maze[i][j] = 0;
           
           
    }
    public static void main(String args[]){
        int maze[][] = {
            {1,0,0,0},
            {1,1,0,1},
            {0,1,0,0},
            {1,1,1,1}
        };
        int ans[][] = new int[4][4];
        for(int i=0 ; i<4 ; i++){
            for(int j=0 ; j<4 ; j++){
                ans[i][j]=0;
            }
        }
        
        solution(maze , 0, 0 ,4 , ans);

        for(int i=0 ; i<4 ; i++){
            for(int j=0 ; j<4 ; j++){
                System.out.print(ans[i][j]);
            }
            System.out.println();
        }
        
    }
}
