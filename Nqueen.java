public class Nqueen {
    public static boolean isSafe(char board[][] , int row , int col , int n){
        //vertical
        for(int i =row ; i>=0 ; i--){
            if(board[i][col] =='Q'){
                return false;
            }
        }

        //diagonaly leftup
        for(int i=row ,  j=col ; i>=0&&j>=0 ; i--,j--){
            if(board[i][j] == 'Q'){
                return false;
            }
        }

        //diagonaly rightup
        for(int i=row ,j=col ; i>=0&&j<n ; i--,j++){
            if(board[i][j]=='Q'){
                return false;
            }
        }
        return true;
    }

    public static void placeQueen(char board[][] , int row , int col ,int n){
        if(row>=n){
            print(board , n);
            return;
        }
        //column
        for(int j = 0 ; j<n ; j++){
            if(isSafe(board , row , j ,n)==true){
            board[row][j] = 'Q';
            
            placeQueen(board , row+1 , col , n);
            board[row][j] = 'X';
            }
           
            
        }
    }
    public static void print(char board[][] , int n){
        System.out.println("----------------");
          for(int i =0 ; i<n ; i++){
            for(int j =0 ; j<n ; j++){
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
          }
    }
    public static void main (String args[]){
        int n = 4;
        char board[][] = new char[n][n];
        for(int i =0 ; i<n ; i++){
            for( int j = 0 ; j<n ; j++){
                board[i][j] = 'X';
            }
        }
        
        placeQueen(board , 0 , 0 , n);
    }
}
