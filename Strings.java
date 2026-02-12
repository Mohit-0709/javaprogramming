import java.util.*;
public class Strings {
    public static boolean isPalindrome(String str){
        for(int i=0; i<str.length()/2 ; i++){
            if(str.charAt(i)!=str.charAt(str.length()-1-i)){
                return false;
            }
        }
        return true;
    }

    public static float shortestPath(String str){
        int x = 0;
        int y = 0;
        for(int i = 0 ; i<str.length() ;i++){
            if(str.charAt(i)=='E'){
                x++;

            }else if(str.charAt(i)=='W'){
                x--;
            }else if(str.charAt(i)=='N'){
                y++;
            }else{
                y--;
            }
        }
         int x2= x*x;
         int y2 =y*y;
         return (float)Math.sqrt(x2+y2);
        
    }

    public static String toUpperCase(String str){
        StringBuilder sb = new StringBuilder("");
        sb.append(Character.toUpperCase(str.charAt(0)));
        for(int i =1 ; i<str.length() ; i++){
            if(str.charAt(i)==' ' && i<str.length()-1){
                sb.append(' ');
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            }else{
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }

    public static String Compress(String str){
        StringBuilder sb = new StringBuilder("");
        for(int i =0 ; i<str.length() ; i++){
            Integer count = 1;
            while(i<str.length()-1 && str.charAt(i)==str.charAt(i+1)){
                count++;
                i++;
            }
             
            sb.append(str.charAt(i));
             
             if(count>1){
                
                sb.append(count.toString());
             }
        }
        return sb.toString();
    }
    public static void main(String args[]){
        // String str = "racepar";
        // System.out.print(isPalindrome(str));

        // String str = "WNEENESENNN";
        // System.out.print(shortestPath(str));

        // String str = "hi, i am mohit rajput";
        // System.out.print(toUpperCase(str));

        String str = "abbcccd";
        System.out.print(Compress(str));
    }
}
