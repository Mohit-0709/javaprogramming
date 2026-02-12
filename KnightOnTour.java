public class KnightOnTour {
    public static void solution(int board[][] , int i , int j , int n , int count){
        if(i<0 || i>=n ||j<0 ||j>=n ||board[i][j]>=0){
            return;
        }

        board[i][j] = count;
        count+=1;
        solution(board , i+1 , j+2 , n , count);
        solution(board , i-1 , j+2 , n , count);
        solution(board , i+2 , j+1 , n , count);
        solution(board , i+2 , j-1 , n , count);
        solution(board , i-1 , j-2 , n , count);
        solution(board , i-2 , j+1 , n , count);
        solution(board , i+1 , j-2 , n , count);
        solution(board , i-2 , j+1 , n , count);
        count-=1;
    }
    public static void main(String args[]){
        int board[][]=new int[8][8];
        for(int i=0 ; i<8 ; i++){
            for(int j=0 ; j<8 ; j++){
                board[i][j]=-1;
            }
        }
        solution(board , 0 , 0 , 8 ,0);
        for(int i=0 ; i<8 ; i++){
            for(int j=0 ; j<8 ; j++){
               System.out.print(board[i][j]+" ");
            }System.out.println();
        }
    }
}
