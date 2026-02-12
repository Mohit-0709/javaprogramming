public class Recursion {

    public static boolean isSorted(int [] arr , int i){
        if(i==arr.length-1){
             return true;
        }

        if(arr[i]>arr[i+1]){
            return false;
        }

        return isSorted(arr, i+1);
    }
   
    public static int firstOcc(int [] arr , int i , int key){
        if(i==arr.length){
            return  -1;
        }
        if(arr[i]==key){
            return i;
        }
        return firstOcc(arr , i+1 , key);
    }

    // public static int lastOcc(int []arr , int i , int key){
    //     if(i==-1){
    //         return -1;
    //     }
    //     if(arr[i]==key){
    //         return i;
    //     }
    //     return lastOcc(arr , i-1 , key);
    // }

    public static int lastOcc(int [] arr , int i , int key){
          if(i==arr.length){
            return -1;
          }
          int isFound = lastOcc(arr , i+1 , key);
          if(isFound==-1 && arr[i]==key ){
            return i;
          }

          return isFound;
    }
    

    public static int power(int x , int n){
        if(n==0){
            return 1;
        }

        return x*power(x,n-1);
    }

    //optimize way of power logn

    public static int optPower(int x , int n){
        if(n==0){
            return 1;
        }
        int halfPower = optPower(x, n/2);
        int halfPowerSquare = halfPower*halfPower;

        //odd
        if(n%2 != 0){
            halfPowerSquare *= x;
        }

        return halfPowerSquare;
    }

    public static int tilingProblem(int n){//board is 2*n
        if(n==0 || n==1){
            return 1;
        }

        int vertical = tilingProblem(n-1);
        int horizontal = tilingProblem(n-2);

        return vertical+horizontal;

    }

    public static void removeDuplicate(String str , int idx  , StringBuilder newstr , boolean [] map){
        if(idx == str.length()){
            System.out.print(newstr);
            return;
        }
        char currChar = str.charAt(idx);
        if(map[currChar-'a']==true){
            removeDuplicate(str , idx+1 , newstr , map);
        }else{
            map[currChar-'a'] = true;
            removeDuplicate(str , idx+1 , newstr.append(currChar) , map);
        }
    }

    public static int freindPairing(int n){
        if(n==1 || n==2){
            return n;
        }

        int single = freindPairing(n-1);
        int pair =  (n-1) *freindPairing(n-2);

        return single+pair;
    }

    public static void printBinaryString(int n , int lastPlace , String str){//should not be consecutive ones
        if(n==0){
            System.out.println(str);
            return;
        }
        printBinaryString(n-1 , 0 , str+"0");
        if(lastPlace ==0){
            printBinaryString(n-1 , 1 , str+"1");
        }
    }

    //print number of substring which start and end with same characters
    public static int subStr(String str , int i , int j , int n){
        if(n==1){
            return 1;
        }
        if(n<=0){
            return 0;
        }
        int res = subStr(str , i+1 , j , n-1) +
                    subStr(str , i , j-1 , n-1) -
                    subStr(str , i+1 , j-1 ,n-2);

       if(str.charAt(i)==str.charAt(j)){
        res++;
       }

       return res;
    }
    public static void main (String [] args)
    {
        // int [] arr = {1,2,9,3,6,5,7};
        // System.out.print(isSorted(arr , 0)) ;
    //    System.out.print(firstOcc(arr ,0 , 3)) ;
    //    System.out.print(lastOcc(arr ,arr.length-1 , 3)) ;
    // System.out.print(lastOcc(arr ,0 , 3)) ;

        //  System.out.print(power(2,10));
        //   System.out.print(optPower(2,5));

        // System.out.print(tilingProblem(2));

        // String str = "appnnacollege";
        // StringBuilder newstr = new StringBuilder();
        // boolean [] map = new boolean[26];
        // removeDuplicate(str , 0 , newstr , map);

        // System.out.print(freindPairing(3));

        // printBinaryString(3 , 0 , "" );

        System.out.print(subStr("aba" , 0 , 2 , 3));

    }
}
