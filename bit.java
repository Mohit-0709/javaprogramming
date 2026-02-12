
public class bit {
    public static void checkEvenOdd(int n){
        int bitmask = 1;
        if((n & bitmask) == 1){
            System.out.println("odd");

        }else{
            System.out.print("even");
        }
    }
     
    public static void checkIthBit(int n , int i){
        int bitmask = 1<<i;
        if((n&bitmask)==0){
            System.out.println("I'th bit is : 0");
        }else{
            System.out.println("I'th is 1");
        }
    }

    public static int setIthBit(int n , int i){
        int bitmask = 1<<i;
        return n|bitmask;
    }

    public static int clearIthBit(int n , int i){
        int bitmask = ~(1<<i);
        return n&bitmask;
    }

    public static int clearIBits(int n , int i){
        int bitmask = (~0)<<i;
        return n&bitmask;
    }

    public static int clearInRange(int n , int i , int j){
        int a = ((~0)<<(j+1));  //111110000000  this is making 1's above j 
        int b = (1<<i)-1;  // 000000111 this will make the 1's less than i by finding a pattern that (2^b -1) 2^b == (1<<b)
        int bitmask = a|b; //this is the final bitmask 
        return n&bitmask;
    }

    public static boolean checkPowOfTwo(int n){
        return ((n)&(n-1))==0;
    }

    public static int countSetBit(int n){
        int count =0;
        while(n>0){
            if((n&1) !=0){
                count++;
            }
            n = n>>1;
        }
        return count;
    }

    public static int fastExponent(int a , int b){ //a^b
         int ans = 1;
         while(b>0){
            if((b&1) != 0){
                ans = ans*a;
            }
            a= a*a;
            b = b>>1;
         }
         return ans;
    }
    public static void main(String args[]){
        // int n = 0;
        // checkEvenOdd(n);
        
        // checkIthBit(10 , 3);

    //    System.out.print(setIthBit(10,2)); 

    //   System.out.print(clearIthBit(10,3)); 
         
    
    //   System.out.print(clearIBits(15,3)); 

    //  System.out.print(clearInRange(10,2,4)); 

    // System.out.print(checkPowOfTwo(15));
    // System.out.print(countSetBit(15));

    System.out.print(fastExponent(3,5));
        
    }
}
