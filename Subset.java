

public class Subset {
    public static void findSubset(String s , String ans , int i){
        if(i==s.length()){
            System.out.println(ans);
            return;
        }
        //choice yes
        findSubset(s , ans+s.charAt(i) , i+1);
        //choice no
        findSubset(s , ans , i+1);
    }

    public static void printPermutation(String s , String ans){
        if(s.length()==0){
            System.out.println(ans);
            return;
        }
        for(int i= 0 ; i<s.length() ; i++){
            char curr = s.charAt(i);
            //remove a character from original string
            // abcde -> ab+de = abde c is removed 
            String newstr = s.substring(0 , i) + s.substring(i+1);
            printPermutation(newstr, ans+curr);
        }

    }
    public static void main (String[] args){
        String s = "abc";
        // findSubset(s , "" , 0);
        printPermutation(s, "");
    }
}
