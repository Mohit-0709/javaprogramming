public class GridWays {//timr complexity O(2^(n+m))
    public static int gridWays(int i , int j , int n  , int m){
        if(i==n-1 && j==m-1){//last target cell one ways
            return 1;
        }else if(i==n || j==m){ //boundary cases
            return 0;
        }

        int w1 = gridWays(i+1 , j , n ,m);
        int w2 = gridWays(i , j+1 , n , m);
        return w1+w2;
    }
    public static void main (String [] args){
        int n=3, m=3;
        System.out.println(gridWays(0,0,n,m));
    }
}

//we can solve this problem by using the maths permutaion formula in linear time
//which is (n-1+m-1)/(n-1)!(m-1)!
//as we know there will be n-1 down operation and m-1 right operation
