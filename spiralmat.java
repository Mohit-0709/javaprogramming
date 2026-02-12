public class spiralmat {
    public static void spiral(int arr[][]){
        int startrow = 0;
        int startcol = 0;
        int endrow = arr.length-1;
        int endcol = arr[0].length-1;
        while(startrow<=endrow && startcol<=endcol){
            //basically our logic is to print the outer boundaries 
            //top
            for(int j = startcol ; j<=endcol ; j++){
                System.out.print(arr[startrow][j]+" ");
            }


            //right
            for(int i = startrow+1 ; i<=endrow ; i++){
                System.out.print(arr[i][endcol] + " ");
            }

            //bottom
            for(int j = endcol-1 ; j>=startcol ; j--){
                //we are apllying this condition bcz if there is only single row remains then we have already printed it in above top boundry 
                if(startrow==endrow){
                    break;
                }
                System.out.print(arr[endrow][j] +" ");
            }
            
            //left
            for(int i = endrow-1 ; i>startrow ; i--){
                if(startcol==endcol){
                    break;
                }
                System.out.print(arr[i][startcol]+" ");
            }

            startrow+=1;
            startcol+=1;
            endrow-=1;
            endcol-=1;
        }

    }

    public static int diagonalSum(int arr[][]){
        int sum =0 ;
        for(int i =0 ; i<arr.length ; i++){
            //sum of primary diaoganal  where i==j
             sum+=arr[i][i];
             //sum of secondary diagonal where i+j == n-1
             if(i!=arr.length-i-1){
                sum+=arr[i][arr.length-i-1];
             }

             
        }
        return sum;
    }

    public static boolean staircaseSearch(int arr[][] , int key){
        //making starting point to top right cell
        //then we will move left or down as key less than or greater then the cell value
        int i = 0;
        int j = arr[0].length-1;
        while(i<arr.length && j>=0){
            if(key==arr[i][j]){
                return true;
            }else if(key>arr[i][j]){
                i++;
            }else {
                j--;
            }
        }
        return false;
    }
    public static void main(String args[]){
        int arr[][] = {
                         {1,2,3},
                         {4,5,6},
                         {7,8,9}
        };

        // spiral(arr);
        // System.out.print(diagonalSum(arr));

        int key = 1;
        if(staircaseSearch(arr,key)){
            System.out.print("found");
        }else{
            System.out.print("not found");
        }
    }
}
