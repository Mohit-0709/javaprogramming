public class KeypadCombinations {
    public static void combinations(char keypad[][] , StringBuilder ans , String input , int pos , int len){
           if(pos==len){
            System.out.println(ans.toString());
            return;
           }else{
            char[] letters = keypad[Character.getNumericValue(input.charAt(pos))];
           for(int i=0 ; i<letters.length ; i++){
            combinations(keypad , new StringBuilder(ans).append(letters[i]) ,input ,pos+1 , len);
           }
           }
           
    }
    public static void main(String args[]){
        char keypad[][] = {
            {},{},
            {'a' , 'b' , 'c'},
            {'d', 'e' , 'f'},
            {'g' ,'h' ,'i'},
            {'j' ,'k' ,'l'},
            {'m' ,'n' ,'o'},
            {'p' ,'q' ,'r','s'},
            { 't' ,'u' ,'v'},
            {'w' ,'x' ,'y' ,'z'}
        };
        combinations(keypad , new StringBuilder() , "23" , 0 ,2);
    }
}
